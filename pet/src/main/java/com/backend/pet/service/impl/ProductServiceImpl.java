package com.backend.pet.service.impl;

import com.backend.pet.dto.ProductDTO;
import com.backend.pet.model.Product;
import com.backend.pet.repository.ProductRepo;
import com.backend.pet.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return productRepo.findById(id);
    }

    @Override
    public Product createProduct(ProductDTO productDTO) {
        Product product = new Product();
        product.setProductName(productDTO.getProductName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(productDTO.getCategory());
        product.setBrand(productDTO.getBrand());
        product.setStockQuantity(productDTO.getStockQuantity());
        product.setImageUrl(productDTO.getImageUrl());
        product.setIsActive(productDTO.getIsActive());
        return productRepo.save(product);
    }

    @Override
    public Product updateProduct(Long id, ProductDTO productDTO) {
        return productRepo.findById(id).map(product -> {
            product.setProductName(productDTO.getProductName());
            product.setDescription(productDTO.getDescription());
            product.setPrice(productDTO.getPrice());
            product.setCategory(productDTO.getCategory());
            product.setBrand(productDTO.getBrand());
            product.setStockQuantity(productDTO.getStockQuantity());
            product.setImageUrl(productDTO.getImageUrl());
            product.setIsActive(productDTO.getIsActive());
            return productRepo.save(product);
        }).orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    @Override
    public void deleteProduct(Long id) {
        productRepo.deleteById(id);
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepo.findAll().stream()
                .filter(product -> category.equalsIgnoreCase(product.getCategory()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> getActiveProducts() {
        return productRepo.findAll().stream()
                .filter(Product::getIsActive)
                .collect(Collectors.toList());
    }
}
