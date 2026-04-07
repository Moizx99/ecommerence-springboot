package com.ecommerce.cart.controller;

import com.ecommerce.cart.dto.AddToCartRequest;
import com.ecommerce.cart.dto.CartResponse;
import com.ecommerce.cart.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

  private final CartService cartService;

  // URL = http://localhost:8080/api/cart/add
  @PostMapping("/add")
  public CartResponse addToCart(@RequestBody @Valid AddToCartRequest request) {
    return cartService.addToCart(request);
  }

  // URL = http://localhost:8080/api/cart/{userId}
  @GetMapping("/{userId}")
  public CartResponse getCart(@PathVariable Long userId) {
    return cartService.getCart(userId);
  }
}