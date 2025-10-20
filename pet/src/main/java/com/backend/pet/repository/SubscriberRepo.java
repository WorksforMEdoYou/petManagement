package com.backend.pet.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.backend.pet.model.Subscriber;

@Repository
public interface SubscriberRepo extends JpaRepository<Subscriber, Long>{
/*
    Repository:
    - JpaRepository: Interface que extende a JpaRepository, que é uma interface que implementa a interfac
    e JPA (Java Persistence API) para realizar operações de CRUD (Create, Read,
    Update, Delete) em uma base de dados.
 */
    @Query("SELECT subscriber FROM Subscriber subscriber WHERE subscriber.email_id = ?1")
    Optional<Subscriber> findByEmail(String emailId);
    @Query("SELECT subscriber FROM Subscriber subscriber WHERE subscriber.unique_id = ?1")
    Optional<Subscriber> findByUniqueId(String uniqueId);
}
