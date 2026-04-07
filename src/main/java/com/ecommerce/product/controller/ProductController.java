package com.ecommerce.product.controller;

import com.ecommerce.exception.dto.ApiResponse;
import com.ecommerce.product.dto.ProductRequest;
import com.ecommerce.product.dto.ProductResponse;
import com.ecommerce.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

  private final ProductService productService;


  // URL = http://localhost:8080/api/products
//  @PostMapping
//  public ProductResponse create(@RequestBody @Valid ProductRequest request) {
//    return productService.create(request);
//  }

  // URL = http://localhost:8080/api/products
  @GetMapping
  public List<ProductResponse> getAll() {
    return productService.getAll();
  }

  // URL = http://localhost:8080/api/products
  @PostMapping
  public ApiResponse<ProductResponse> create(@RequestBody @Valid ProductRequest request) {

    ProductResponse response = productService.create(request);

    return ApiResponse.<ProductResponse>builder()
            .success(true)
            .message("Product created successfully")
            .data(response)
            .timestamp(java.time.LocalDateTime.now())
            .build();
  }
}