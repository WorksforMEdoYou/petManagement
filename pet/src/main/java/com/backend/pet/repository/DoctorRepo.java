package com.backend.pet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.pet.model.Doctor;

@Repository
public interface DoctorRepo extends JpaRepository<Doctor, Long> {
/*
    Repository:

    the repository interface is used to interact with the database. It extends JpaRepository which is a Spring Data JPA interfac
    that provides basic CRUD operations.
    
 */
}
