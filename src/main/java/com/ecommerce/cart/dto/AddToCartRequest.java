package com.ecommerce.cart.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddToCartRequest {

  @NotNull
  private Long userId;

  @NotNull
  private Long productId;

  @NotNull
  @Min(1)
  private Integer quantity;
}