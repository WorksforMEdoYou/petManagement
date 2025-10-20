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
@Table(name = "qualification")
public class Qualification {
    @Id // creates the id for the table
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long qualification_id;
    @Column(unique = true, name="unique_id")
    private String unique_id;
    @Column(name="qualification_name")
    private String qualification_name;
    private String created_on;
    private String updated_on;
    private String created_by;
    private String updated_by;
    @Version
    private Long version;
}
