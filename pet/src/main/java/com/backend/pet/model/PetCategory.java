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
@Table(name = "pet_category")
public class PetCategory {
    @Id // creates the id for the table
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pet_cat_id;
    @Column(unique = true)
    private String unique_id;
    private String pet_type;
    private String created_on;
    private String updated_on;
    private String created_by;
    private String updated_by;
    private Long version;
}