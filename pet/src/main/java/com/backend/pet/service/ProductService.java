package com.backend.pet.service;

import com.backend.pet.dto.ProductDTO;
import com.backend.pet.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Product> getAllProducts();
    Optional<Product> getProductById(Long id);
    Product createProduct(ProductDTO productDTO);
    Product updateProduct(Long id, ProductDTO productDTO);
    void deleteProduct(Long id);
    List<Product> getProductsByCategory(String category);
    List<Product> getActiveProducts();
}
