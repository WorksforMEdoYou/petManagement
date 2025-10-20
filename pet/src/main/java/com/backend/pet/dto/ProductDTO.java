package com.backend.pet.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    private String productName;
    private String description;
    private BigDecimal price;
    private String category;
    private String brand;
    private Integer stockQuantity;
    private String imageUrl;
    private Boolean isActive;
}
