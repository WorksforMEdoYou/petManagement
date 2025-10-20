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
@Table(name = "pets")
public class Pets {
    @Id // creates the id for the table
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pet_id;
    @Column(unique = true)
    private String unique_id;

    @ManyToOne
    @JoinColumn(name = "pet_cat_id", nullable = false)
    private PetCategory pet_cat_id;

    @ManyToOne
    @JoinColumn(name = "subscriber_id", nullable = false)
    private Subscriber subscriber_id;

    private String pet_name;
    private int age;
    private String breed;
    private String created_on;
    private String updated_on;
    private String created_by;
    private String updated_by;
    private Long version;
}
