package com.backend.pet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.pet.model.DoctorAppointment;

@Repository
public interface DoctorAppointmentRepo extends JpaRepository<DoctorAppointment, Long> {
/*
    Repository:
    1. JpaRepository
    2. Spring Data JPA
    3. Spring Data Commons
 */
}
