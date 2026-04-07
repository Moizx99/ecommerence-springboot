package com.ecommerce.category.service;

import com.ecommerce.category.dto.CategoryRequest;
import com.ecommerce.category.dto.CategoryResponse;
import com.ecommerce.category.entity.Category;
import com.ecommerce.category.mapper.CategoryMapper;
import com.ecommerce.category.repository.CategoryRepository;
import com.ecommerce.exception.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

  private final CategoryRepository categoryRepository;

  @Override
  public CategoryResponse create(CategoryRequest request) {

    if (categoryRepository.findByName(request.getName()).isPresent()) {
      throw new BadRequestException("Category already exists");
    }

    Category category = CategoryMapper.toEntity(request);
    Category saved = categoryRepository.save(category);

    return CategoryMapper.toResponse(saved);
  }

  @Override
  public List<CategoryResponse> getAll() {
    return categoryRepository.findAll()
            .stream()
            .map(CategoryMapper::toResponse)
            .toList();
  }
}