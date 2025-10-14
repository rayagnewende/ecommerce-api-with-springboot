package com.ecommerce.app.service;

import com.ecommerce.app.exceptions.ResourceNotFoundException;
import com.ecommerce.app.model.Category;
import com.ecommerce.app.model.Product;
import com.ecommerce.app.payload.ProductDTO;
import com.ecommerce.app.payload.ProductResponse;
import com.ecommerce.app.repository.CategoryRepository;
import com.ecommerce.app.repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService{

    @Autowired
    ProductRepository productRepository ;

    @Autowired
    CategoryRepository categoryRepository ;

    @Autowired
   private  ModelMapper modelMapper ;

    @Autowired
    FileService fileService;

    @Value("${project.images}")
    private String path ;

    @Override
    public ProductDTO addProduct(Product product, Long categoryId) {
        Category category =  categoryRepository.findById(categoryId)
                .orElseThrow( () -> new ResourceNotFoundException("Category", "Category", categoryId));

         product.setImage("default.png");
         product.setCategory(category);
         double specialPrice = product.getPrice() - (product.getDiscount() * 0.01) * product.getPrice() ;
         product.setSpecialPrice(specialPrice);
         Product saveProduct = productRepository.save(product);

        return modelMapper.map(saveProduct, ProductDTO.class);
    }


    public ProductResponse getAllProducts(){
        List<Product> listOfProducts = productRepository.findAll();
        List<ProductDTO> convertProducts = (List<ProductDTO>) listOfProducts.stream()
                                           .map( product  -> modelMapper.map(product,ProductDTO.class))
                                           .toList();

        ProductResponse products = new ProductResponse();
        products.setContent(convertProducts);

        return products;
    }

    @Override
    public ProductResponse findByCategoryOrderByPriceAsc(Long categoryId) {
        Category category =  categoryRepository.findById(categoryId)
                .orElseThrow( () -> new ResourceNotFoundException("Category", "Category", categoryId));

        List<Product> listOfProductsFromCategory = productRepository.findByCategoryOrderByPriceAsc(category);
        List<ProductDTO> convertProducts = (List<ProductDTO>) listOfProductsFromCategory.stream()
                .map( product  -> modelMapper.map(product,ProductDTO.class))
                .toList();

        ProductResponse products = new ProductResponse();
        products.setContent(convertProducts);

        return products;
    }

    @Override
    public ProductResponse findByProductNameLikeIgnoreCase(String keyword) {
        List<Product> productsListByKeywords = productRepository.findByProductNameLikeIgnoreCase("%" + keyword + "%");
        List<ProductDTO> convertProducts = (List<ProductDTO>) productsListByKeywords.stream()
                .map( product  -> modelMapper.map(product,ProductDTO.class))
                .toList();

        ProductResponse products = new ProductResponse();
        products.setContent(convertProducts);

        return products;
    }

    @Override
    public ProductDTO updateProduct(Long productId, Product product) {
        Product existingProduct = productRepository.findById(productId)
                                  .orElseThrow( () -> new ResourceNotFoundException("Product", "productId", productId));

        existingProduct.setProductName(product.getProductName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setDiscount(product.getDiscount());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setQuantity(product.getQuantity());
        existingProduct.setSpecialPrice(product.getSpecialPrice());


        Product saveProduct = productRepository.save(existingProduct);
        return modelMapper.map(saveProduct, ProductDTO.class);
    }

    @Override
    public ProductDTO deleteProduct(Long productId) {
        Product existingProduct = productRepository.findById(productId)
                .orElseThrow( () -> new ResourceNotFoundException("Product", "productId", productId));

        productRepository.deleteById(productId);
       return modelMapper.map(existingProduct, ProductDTO.class);
    }

    @Override
    public ProductDTO updateProductImage(Long productId, MultipartFile image) throws IOException {

        Product existingProduct = productRepository.findById(productId)
                .orElseThrow( () -> new ResourceNotFoundException("Product", "productId", productId));


        String fileName = fileService.uploadImage(path, image);

        existingProduct.setImage(fileName);

        Product saveProduct = productRepository.save(existingProduct);

        return modelMapper.map(saveProduct, ProductDTO.class);
    }



}
