package com.backend.pet.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@AllArgsConstructor  // creates the constructor
@NoArgsConstructor  // creates the default constructor
@Data   // creates the getters and setters
@Entity // creates the table using Hybernate
@Table(name = "doctor_clinic")
public class DoctorClinic {
    @Id // creates the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clinic_id;
    @Column(unique = true)
    private String unique_id;

    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor_id;
    
    private String name;
    private String about;
    private String address;
    private String latitude;
    private String longitude;
    private Long mobile;
    private String visiting_hours;
    private String created_on;
    private String updated_on;
    private String created_by;
    private String updated_by;
    private Long version;
}
