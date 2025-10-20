package com.backend.pet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.pet.model.Prescription;

@Repository
public interface PrescriptionRepo extends JpaRepository<Prescription, Long>{
/*
    Repository:
    - JpaRepository: extends CrudRepository 
    - CrudRepository: extends Repository
    - Repository: interface
 */
}
