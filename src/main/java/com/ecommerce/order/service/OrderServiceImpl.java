package com.ecommerce.order.service;

import com.ecommerce.cart.Repository.CartRepository;
import com.ecommerce.cart.entity.Cart;
import com.ecommerce.exception.BadRequestException;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.order.dto.OrderItemResponse;
import com.ecommerce.order.dto.OrderResponse;
import com.ecommerce.order.dto.PlaceOrderRequest;
import com.ecommerce.order.entity.Order;
import com.ecommerce.order.entity.OrderItem;
import com.ecommerce.order.mapper.OrderMapper;
import com.ecommerce.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {



  private final CartRepository cartRepository;
  private final OrderRepository orderRepository;



  @Transactional
  @Override
  public OrderResponse placeOrder(PlaceOrderRequest request) {

    // 1. Get Cart
    Cart cart = cartRepository.findByUserId(request.getUserId())
            .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

    if (cart.getItems() == null || cart.getItems().isEmpty()) {
      throw new BadRequestException("Cart is empty");
    }

    // 2. Convert CartItems → OrderItems
    List<OrderItem> orderItems = cart.getItems().stream()
            .map(cartItem -> OrderItem.builder()
                    .productId(cartItem.getProduct().getId())
                    .productName(cartItem.getProduct().getName())
                    .quantity(cartItem.getQuantity())
                    .price(cartItem.getProduct().getPrice())
                    .build()
            )
            .toList();

    // 3. Calculate total
    BigDecimal total = orderItems.stream()
            .map(i -> i.getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);

    // 4. Create Order
    Order order = Order.builder()
            .userId(request.getUserId())
            .status("PENDING")
            .totalPrice(total)
            .items(orderItems)
            .build();

    // 5. Set relationship
    orderItems.forEach(item -> item.setOrder(order));

    Order saved = orderRepository.save(order);



    // 6. Clear cart
    cart.getItems().clear();
    cartRepository.save(cart);

    return mapToResponse(saved);
  }

  @Override
  public List<OrderResponse> getOrdersByUser(Long userId) {
    return orderRepository.findByUserId(userId)
            .stream()
            .map(this::mapToResponse)
            .toList();
  }

  private OrderResponse mapToResponse(Order order) {

    List<OrderItemResponse> items = order.getItems()
            .stream()
            .map(OrderMapper::toItemResponse)
            .toList();

    return OrderResponse.builder()
            .orderId(order.getId())
            .userId(order.getUserId())
            .status(order.getStatus())
            .totalPrice(order.getTotalPrice().doubleValue())
            .items(items)
            .build();
  }
}