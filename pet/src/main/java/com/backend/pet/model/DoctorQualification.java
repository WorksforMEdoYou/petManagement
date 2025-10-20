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
@Table(name="doctor_qualification")
public class DoctorQualification {
    @Id // creates the id for the table
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long doctor_qualification_id;
    @Column(unique = true)
    private String unique_id;

    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor_id;

    @ManyToOne
    @JoinColumn(name = "qualification_id", nullable = false)
    private Qualification qualification_id;

    @ManyToOne
    @JoinColumn(name = "specialization_id", nullable = false)
    private Specialization specialization_id;

    private String passing_year;
    private String created_on;
    private String updated_on;
    private String created_by;
    private String updated_by;
    private Long version;
}