package com.backend.pet.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@AllArgsConstructor  // creates the constructor
@NoArgsConstructor  // creates the default constructor
@Data   // creates the getters and setters
@Entity // creates the table using hybernate
@Table(name = "specialization")
public class Specialization {
    @Id // creates the id for the table
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long specialization_id;
    @Column(name = "unique_id", unique = true)
    private String unique_id;
    @Column(name = "specialization_name")
    private String specialization_name;
    private String created_on;
    private String updated_on;
    private String created_by;
    private String updated_by;
    @Version
    private Long version;
}
