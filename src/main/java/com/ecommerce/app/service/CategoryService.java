package com.ecommerce.app.service;

import com.ecommerce.app.model.Category;

import java.util.List;

public interface CategoryService {
    public List<Category> getAllCategories();
    public void createCategory(Category category);
}
