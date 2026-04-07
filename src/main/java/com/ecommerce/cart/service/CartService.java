package com.ecommerce.cart.service;

import com.ecommerce.cart.dto.AddToCartRequest;
import com.ecommerce.cart.dto.CartResponse;

public interface CartService {
  CartResponse addToCart(AddToCartRequest request);

  CartResponse getCart(Long userId);
}
