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
@Entity // create the table using the hybernate
@Table(name = "medicie_prescribed")
public class MediciePrescribed {
    @Id // creates the id for the table
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long medicine_prescribed_id;
    @Column(unique = true)
    private String unique_id;

    @ManyToOne
    @JoinColumn(name = "prescription_id", nullable = false)
    private Prescription prescription_id;

    private String medicine_name;
    private String intake_timing;
    private String dosage_timing;
    private String created_on;
    private String updated_on;
    private String created_by;
    private String updated_by; 
    private Long version;
}
