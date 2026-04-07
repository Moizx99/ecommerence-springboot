package com.ecommerce.cart.mapper;

import com.ecommerce.cart.dto.CartItemResponse;
import com.ecommerce.cart.entity.CartItem;

public class CartMapper {

  public static CartItemResponse toItemResponse(CartItem item) {
    return CartItemResponse.builder()
            .productId(item.getProduct().getId())
            .productName(item.getProduct().getName())
            .quantity(item.getQuantity())
            .price(item.getProduct().getPrice().doubleValue())
            .build();
  }
}