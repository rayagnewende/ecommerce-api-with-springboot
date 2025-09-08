package com.ecommerce.app.service;

import com.ecommerce.app.exceptions.APIException;
import com.ecommerce.app.exceptions.ResourceNotFoundException;
import com.ecommerce.app.model.Category;
import com.ecommerce.app.payload.CategoryDTO;
import com.ecommerce.app.payload.CategoryResponse;
import com.ecommerce.app.repository.CategoryRepository;
import org.modelmapper.ModelMapper;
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
     @Autowired
    private ModelMapper modelMapper ;

    @Override
    public CategoryResponse getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        if(categories.isEmpty())
        {
            throw new APIException("Il n'existe pas encore de catégories");
        }
        List<CategoryDTO> categoryDTOS = categories.stream()
                .map( category -> modelMapper.map(category,CategoryDTO.class))
                .toList();
        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setContent(categoryDTOS);
        return categoryResponse;
    }

    @Override
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        Category category = modelMapper.map(categoryDTO, Category.class);
      Category dbCategoryFound = categoryRepository.findByCategoryName(category.getCategoryName());
      if(dbCategoryFound != null)
      {
          throw new APIException("la categorie avec le nom" + category.getCategoryName() + "existe déjà!");
      }
        Category saveCategory = categoryRepository.save(category);
       return modelMapper.map(saveCategory,CategoryDTO.class );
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
