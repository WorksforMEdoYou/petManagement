package com.backend.pet.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.backend.pet.model.Qualification;

@Repository
public interface QualificationRepo extends JpaRepository<Qualification, Long>{
    /* Repository:

        The Repository is responsible for the CRUD operations in the database.
        It is a interface that extends JpaRepository, which is a Spring Data JPA interface.
        JpaRepository is a generic interface that provides basic CRUD operations.

    */
    @Query("SELECT q FROM Qualification q WHERE q.unique_id = ?1")
    Optional<Qualification> findByUniqueId(String unique_id);
    @Query("SELECT COUNT(q) > 0 FROM Qualification q WHERE LOWER(q.qualification_name) = LOWER(?1)")
    boolean existsByQualification_nameIgnoreCase(String qualification_name);
}
