package com.ecommerce.order.controller;


import com.ecommerce.exception.dto.ApiResponse;
import com.ecommerce.order.dto.OrderResponse;
import com.ecommerce.order.dto.PlaceOrderRequest;
import com.ecommerce.order.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

  private final OrderService orderService;

  // URL = http://localhost:8080/api/orders
//  @PostMapping
//  public OrderResponse placeOrder(@RequestBody @Valid PlaceOrderRequest request) {
//    return orderService.placeOrder(request);
//  }
  @PostMapping
  public ApiResponse<OrderResponse> placeOrder(@RequestBody @Valid PlaceOrderRequest request) {

    OrderResponse response = orderService.placeOrder(request);

    return ApiResponse.<OrderResponse>builder()
            .success(true)
            .message("Order placed successfully")
            .data(response)
            .timestamp(LocalDateTime.now())
            .build();
  }

  // URL = http://localhost:8080/api/orders/{userId}
//  @GetMapping("/{userId}")
//  public List<OrderResponse> getOrders(@PathVariable Long userId) {
//    return orderService.getOrdersByUser(userId);
//  }
//}
  @GetMapping("/{userId}")
  public ApiResponse<List<OrderResponse>> getOrders(@PathVariable Long userId) {

    List<OrderResponse> response = orderService.getOrdersByUser(userId);

    return ApiResponse.<List<OrderResponse>>builder()
            .success(true)
            .message("Orders fetched successfully")
            .data(response)
            .timestamp(LocalDateTime.now())
            .build();
  }
}