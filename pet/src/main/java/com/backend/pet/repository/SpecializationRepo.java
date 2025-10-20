package com.backend.pet.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.backend.pet.model.Specialization;

@Repository
public interface SpecializationRepo extends JpaRepository<Specialization, Long>{
/* 
    Repository:
    
    the Repository is reposible for the CRUD operations in the database.
    It is a interface that extends JpaRepository, which is a Spring Data JPA interface.
    JpaRepository is a generic interface that provides basic CRUD operations.
    
*/
@Query("SELECT s FROM Specialization s WHERE s.unique_id = ?1")
Optional<Specialization> findByUniqueId(String unique_id);
@Query("SELECT COUNT(s) > 0 FROM Specialization s WHERE LOWER(s.specialization_name) = LOWER(?1)")
boolean existsBySpecialization_nameIgnoreCase(String specialization_name);
}
