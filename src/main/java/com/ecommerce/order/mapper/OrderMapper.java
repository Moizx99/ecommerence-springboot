package com.ecommerce.order.mapper;

import com.ecommerce.order.dto.OrderItemResponse;
import com.ecommerce.order.entity.OrderItem;

public class OrderMapper {

  public static OrderItemResponse toItemResponse(OrderItem item) {
    return OrderItemResponse.builder()
            .productName(item.getProductName())
            .quantity(item.getQuantity())
            .price(item.getPrice().doubleValue())
            .build();
  }
}