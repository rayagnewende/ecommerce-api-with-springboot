package com.ecommerce.app.service;
import com.ecommerce.app.exceptions.APIException;
import com.ecommerce.app.exceptions.ResourceNotFoundException;
import com.ecommerce.app.model.Category;
import com.ecommerce.app.payload.CategoryDTO;
import com.ecommerce.app.payload.CategoryResponse;
import com.ecommerce.app.repository.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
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
    public CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize, String sortBy,String  sortOrder) {
        Sort sortAndOrderBy = sortOrder.equalsIgnoreCase("asc")
                                    ? Sort.by(sortBy).ascending()
                                     : Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber, pageSize,sortAndOrderBy);
        Page<Category> categoryPage = categoryRepository.findAll(pageDetails);
        List<Category> categories = categoryPage.getContent();
        if(categories.isEmpty())
        {
            throw new APIException("Il n'existe pas encore de catégories");
        }
        List<CategoryDTO> categoryDTOS = categories.stream()
                .map( category -> modelMapper.map(category,CategoryDTO.class))
                .toList();
        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setContent(categoryDTOS);
        categoryResponse.setPageNumber(categoryPage.getNumber());
        categoryResponse.setPageSize(categoryPage.getSize());
        categoryResponse.setTotalElements(categoryPage.getTotalElements());
        categoryResponse.setTotalPages(categoryPage.getTotalPages());
        categoryResponse.setLastPage(categoryPage.isLast());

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
    public CategoryDTO deleteCategory(Long categoryId) {
        Optional<Category> categoryOptional = categoryRepository.findById(categoryId);
        Category category = categoryOptional
                           .orElseThrow(() -> new ResourceNotFoundException("Category", "CategoryId",categoryId));
          categoryRepository.delete(category);
        return modelMapper.map(category,CategoryDTO.class );

    }

    @Override
    public CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId) {
        Category category = modelMapper.map(categoryDTO, Category.class);
        Optional<Category> categoryOptional = categoryRepository.findById(categoryId);
        Category modifiedCategory = categoryOptional
                .orElseThrow(() -> new ResourceNotFoundException("Category", "CategoryId",categoryId));
        category.setCategoryId(categoryId);
        Category newCategory = categoryRepository.save(category);
        return modelMapper.map(newCategory,CategoryDTO.class );

    }
}
