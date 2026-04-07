package com.ecommerce.cart.service;


import com.ecommerce.cart.Repository.CartRepository;
import com.ecommerce.cart.dto.AddToCartRequest;
import com.ecommerce.cart.dto.CartItemResponse;
import com.ecommerce.cart.dto.CartResponse;
import com.ecommerce.cart.entity.Cart;
import com.ecommerce.cart.entity.CartItem;
import com.ecommerce.cart.mapper.CartMapper;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.product.entity.Product;
import com.ecommerce.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

  private final CartRepository cartRepository;
  private final ProductRepository productRepository;

  @Transactional
  @Override
  public CartResponse addToCart(AddToCartRequest request) {

    // 1. Get or create cart
    Cart cart = cartRepository.findByUserId(request.getUserId())
            .orElseGet(() -> cartRepository.save(
                    Cart.builder()
                            .userId(request.getUserId())
                            .build()
            ));

    // 2. Get product
    Product product = productRepository.findById(request.getProductId())
            .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

    // 3. Check if item already exists
    CartItem existingItem = cart.getItems().stream()
            .filter(i -> i.getProduct().getId().equals(product.getId()))
            .findFirst()
            .orElse(null);

    if (existingItem != null) {
      existingItem.setQuantity(existingItem.getQuantity() + request.getQuantity());
    } else {
      CartItem newItem = CartItem.builder()
              .product(product)
              .quantity(request.getQuantity())
              .cart(cart)
              .build();

      cart.getItems().add(newItem);
    }

    Cart saved = cartRepository.save(cart);

    return mapToResponse(saved);
  }

  @Override
  public CartResponse getCart(Long userId) {

    Cart cart = cartRepository.findByUserId(userId)
            .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

    return mapToResponse(cart);
  }

  private CartResponse mapToResponse(Cart cart) {

    List<CartItemResponse> items = cart.getItems()
            .stream()
            .map(CartMapper::toItemResponse)
            .toList();

    double total = items.stream()
            .mapToDouble(i -> i.getPrice() * i.getQuantity())
            .sum();

    return CartResponse.builder()
            .cartId(cart.getId())
            .userId(cart.getUserId())
            .items(items)
            .totalPrice(total)
            .build();
  }
}