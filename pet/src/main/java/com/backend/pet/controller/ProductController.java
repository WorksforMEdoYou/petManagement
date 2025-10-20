package com.backend.pet.controller;

import com.backend.pet.dto.ApiResponseDTO;
import com.backend.pet.dto.ProductDTO;
import com.backend.pet.model.Product;
import com.backend.pet.service.ProductService;
import com.backend.pet.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public ApiResponseDTO<List<Product>> getAllProducts() {
        try {
            List<Product> products = productService.getAllProducts();
            return ResponseUtil.success(products);
        } catch (Exception e) {
            return ResponseUtil.error("Failed to fetch products", "FETCH_ERROR", e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Product>> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(product -> ResponseEntity.ok(ResponseUtil.success(product)))
                .orElse(ResponseEntity.ok(ResponseUtil.error("Product not found", "NOT_FOUND", "Product with id " + id + " not found")));
    }

    @PostMapping
    public ApiResponseDTO<Product> createProduct(@RequestBody ProductDTO productDTO) {
        try {
            Product createdProduct = productService.createProduct(productDTO);
            return ResponseUtil.success(createdProduct);
        } catch (Exception e) {
            return ResponseUtil.error("Failed to create product", "CREATE_ERROR", e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ApiResponseDTO<Product> updateProduct(@PathVariable Long id, @RequestBody ProductDTO productDTO) {
        try {
            Product updatedProduct = productService.updateProduct(id, productDTO);
            return ResponseUtil.success(updatedProduct);
        } catch (Exception e) {
            return ResponseUtil.error("Failed to update product", "UPDATE_ERROR", e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ApiResponseDTO<Void> deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteProduct(id);
            return ResponseUtil.success();
        } catch (Exception e) {
            return ResponseUtil.error("Failed to delete product", "DELETE_ERROR", e.getMessage());
        }
    }

    @GetMapping("/category/{category}")
    public ApiResponseDTO<List<Product>> getProductsByCategory(@PathVariable String category) {
        try {
            List<Product> products = productService.getProductsByCategory(category);
            return ResponseUtil.success(products);
        } catch (Exception e) {
            return ResponseUtil.error("Failed to fetch products by category", "FETCH_ERROR", e.getMessage());
        }
    }

    @GetMapping("/active")
    public ApiResponseDTO<List<Product>> getActiveProducts() {
        try {
            List<Product> products = productService.getActiveProducts();
            return ResponseUtil.success(products);
        } catch (Exception e) {
            return ResponseUtil.error("Failed to fetch active products", "FETCH_ERROR", e.getMessage());
        }
    }
}
