package com.backend.pet.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@AllArgsConstructor  // creates the constructor
@NoArgsConstructor  // creates the default constructor
@Data   // creates the getters and setters
@Entity // creates the table using Hybernate
@Table(name = "doctor")
public class Doctor {
    @Id // creates the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long doctor_id;
    @Column(unique = true)
    private String unique_id;
    private String first_name;
    private String last_name;
    private String about;
    private String email_id;
    private Long mobile;
    private String hpr_id;
    private String mci_id;
    private String created_on;
    private String updated_on;
    private String created_by;
    private String updated_by;
    private Long version;
}
