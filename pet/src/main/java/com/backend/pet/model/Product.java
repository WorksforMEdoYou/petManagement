package com.backend.pet.model;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "products")
@Schema(description = "Enhanced Product entity with additional fields for comprehensive product management")
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique identifier for the product", example = "1")
    private Long id;
    
    @Column(name = "product_name", nullable = false, length = 100)
    @Schema(description = "Name of the product", example = "Dog Food Premium")
    private String productName;
    
    @Column(name = "description", columnDefinition = "TEXT")
    @Schema(description = "Detailed description of the product", example = "High-quality premium dog food for adult dogs")
    private String description;
    
    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    @Schema(description = "Price of the product", example = "1500.00")
    private BigDecimal price;
    
    @Column(name = "category", length = 50)
    @Schema(description = "Product category", example = "Pet Food")
    private String category;
    
    @Column(name = "brand", length = 50)
    @Schema(description = "Brand name", example = "Royal Canin")
    private String brand;
    
    @Column(name = "stock_quantity")
    @Schema(description = "Available stock quantity", example = "50")
    private Integer stockQuantity = 0;
    
    @Column(name = "image_url")
    @Schema(description = "URL of product image", example = "https://example.com/dog-food.jpg")
    private String imageUrl;
    
    @Column(name = "is_active")
    @Schema(description = "Product availability status", example = "true")
    private Boolean isActive = true;
    
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
