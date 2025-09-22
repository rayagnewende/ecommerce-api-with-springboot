package com.ecommerce.app.controller;

import com.ecommerce.app.model.Product;
import com.ecommerce.app.payload.ProductDTO;
import com.ecommerce.app.payload.ProductResponse;
import com.ecommerce.app.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ProductController {
    @Autowired
    ProductService productService ;


    @PostMapping("/admin/categories/{categoryId}/product")
    public ResponseEntity<ProductDTO> addProduct(@RequestBody Product product, @PathVariable Long categoryId){
         ProductDTO productDTO =   productService.addProduct(product, categoryId);
         System.out.println(productDTO);
         return new ResponseEntity<>(productDTO, HttpStatus.CREATED);
    }
    @GetMapping("/public/categories/{categoryId}/products")
    public ResponseEntity<ProductResponse> searchProductsByCategory(@PathVariable Long categoryId){
        ProductResponse products = productService.findByCategoryOrderByPriceAsc(categoryId);

        return new ResponseEntity<>(products, HttpStatus.OK);

    }
    @GetMapping("/public/products")
    public ResponseEntity<ProductResponse> getAllProducts(){
       ProductResponse products =  productService.getAllProducts();
        return new ResponseEntity<>(products, HttpStatus.OK);
    }
    @GetMapping("/public/products/keywords/{keyword}")
    public ResponseEntity<ProductResponse> searchProductsByKeyword(@PathVariable String keyword) {
        ProductResponse products =  productService.findByProductNameLikeIgnoreCase(keyword);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

}
