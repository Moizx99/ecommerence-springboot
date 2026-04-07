package com.ecommerce.product.service;

import com.ecommerce.product.dto.ProductRequest;
import com.ecommerce.product.dto.ProductResponse;

import java.util.List;

public interface ProductService {

  ProductResponse create(ProductRequest request);

  List<ProductResponse> getAll();
}