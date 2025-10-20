package com.backend.pet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.pet.model.DoctorQualification;

@Repository
public interface DoctorQualificationRepo extends JpaRepository<DoctorQualification, Long> {
/*
    Repository:

    the Repository is repsonsible for the CRUD operations on the database.
    It is used to interact with the database and perform operations like insert, update, delete, select etc.
    It is a Spring Data JPA interface that extends JpaRepository interface.
 */
}
