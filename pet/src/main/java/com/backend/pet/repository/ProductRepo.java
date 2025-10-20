package com.backend.pet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.backend.pet.model.Product;

public interface ProductRepo extends JpaRepository<Product, Long> {
    
}
