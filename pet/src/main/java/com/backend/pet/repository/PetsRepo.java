package com.backend.pet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.pet.model.Pets;

@Repository
public interface PetsRepo extends JpaRepository<Pets, Long>{
    /*
        Repository:

        the repository is responsible for the create the table and communication for the database
    */
    
}
