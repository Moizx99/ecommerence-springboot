package com.ecommerce.category.controller;

import com.ecommerce.category.dto.CategoryRequest;
import com.ecommerce.category.dto.CategoryResponse;
import com.ecommerce.category.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

  private final CategoryService categoryService;

  // URL = http://localhost:8080/api/categories
  @PostMapping
  public CategoryResponse create(@RequestBody @Valid CategoryRequest request) {
    return categoryService.create(request);
  }

  // URL = http://localhost:8080/api/categories
  @GetMapping
  public List<CategoryResponse> getAll() {
    return categoryService.getAll();
  }

}