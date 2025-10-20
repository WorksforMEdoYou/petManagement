package com.backend.pet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.pet.model.DoctorClinic;

@Repository
public interface DoctorClinicRepo extends JpaRepository<DoctorClinic, Long> {
/* 
  Repository:

  the interface is annotated with @Repository, which indicates that it is a Spring Data JPA repository.
  The JpaRepository interface is extended, which provides basic CRUD operations for the DoctorClinic entity.
  The generic type parameters are set to DoctorClinic and Long, which indicates that the repository will manage DoctorClinic objects with a primary key of type Long.
  
*/
}
