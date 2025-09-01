package com.ecommerce.app.service;

import com.ecommerce.app.exceptions.APIException;
import com.ecommerce.app.exceptions.ResourceNotFoundException;
import com.ecommerce.app.model.Category;
import com.ecommerce.app.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService{
  //  private List<Category> categories = new ArrayList<>();
   // private Long nextId = 1L;
    @Autowired
    private CategoryRepository categoryRepository;


    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public void createCategory(Category category) {
      Category saveCategory = categoryRepository.findByCategoryName(category.getCategoryName());
      if(saveCategory != null)
      {
          throw new APIException("la categorie avec le nom" + category.getCategoryName() + "existe déjà!");
      }
        categoryRepository.save(category);
    }

    @Override
    public String deleteCategory(Long categoryId) {
        Optional<Category> categoryOptional = categoryRepository.findById(categoryId);
        Category category = categoryOptional
                           .orElseThrow(() -> new ResourceNotFoundException("Category", "CategoryId",categoryId));
        categoryRepository.delete(category);
        return "la categorie dont l'ID est :" + categoryId + " a été supprimé avec succès" ;

    }

    @Override
    public Category updateCategory(Category category, Long categoryId) {
        Optional<Category> categoryOptional = categoryRepository.findById(categoryId);
        Category modifiedCategory = categoryOptional
                .orElseThrow(() -> new ResourceNotFoundException("Category", "CategoryId",categoryId));
        category.setCategoryId(categoryId);
        Category newCategory = categoryRepository.save(category);
        return newCategory;

    }
}
