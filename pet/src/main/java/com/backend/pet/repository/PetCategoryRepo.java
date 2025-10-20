package com.backend.pet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import com.backend.pet.model.PetCategory;

@Repository
public interface PetCategoryRepo extends JpaRepository<PetCategory, Long> {
    /* 
        Repository
        the repository is repsonsible for the basic Crud operations. 
    */
    @Query("SELECT pc FROM PetCategory pc WHERE pc.unique_id = ?1")
    Optional<PetCategory> findByUniqueId(String unique_id);
    @Query("SELECT COUNT(pc) > 0 FROM PetCategory pc WHERE LOWER(pc.pet_type) = LOWER(?1)")
    boolean existsByPet_typeIgnoreCase(String pet_type);
}
