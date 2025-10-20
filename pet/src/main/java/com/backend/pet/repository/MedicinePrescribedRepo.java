package com.backend.pet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.pet.model.MediciePrescribed;

@Repository
public interface MedicinePrescribedRepo extends JpaRepository<MediciePrescribed, Long> {
/*
    Repository:

    the Repository interface is used to interact with the database. It extends JpaRepository interface which provides basic CRUD operations.
    The JpaRepository interface is a Spring Data JPA interface that provides a basic implementation of the Repository interface .
*/
}
