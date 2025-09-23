package com.ecommerce.app.service;

import com.ecommerce.app.model.Product;
import com.ecommerce.app.payload.ProductDTO;
import com.ecommerce.app.payload.ProductResponse;

public interface ProductService {
    ProductDTO addProduct(Product product, Long categoryId);

    ProductResponse getAllProducts();

    ProductResponse findByCategoryOrderByPriceAsc(Long categoryId);

    ProductResponse findByProductNameLikeIgnoreCase(String keyword);

    ProductDTO updateProduct(Long productId, Product product);

    ProductDTO deleteProduct(Long productId);
}
