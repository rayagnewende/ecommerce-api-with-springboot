package com.ecommerce.app.service;

import com.ecommerce.app.model.Category;
import com.ecommerce.app.payload.CategoryResponse;

import java.util.List;

public interface CategoryService {
    public CategoryResponse getAllCategories();
    public void createCategory(Category category);

    String deleteCategory(Long categoryId);

    Category updateCategory(Category category, Long categoryId);
}
