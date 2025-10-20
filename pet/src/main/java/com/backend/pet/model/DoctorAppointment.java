package com.backend.pet.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@AllArgsConstructor  // creates the constructor
@NoArgsConstructor  // creates the default constructor
@Data   // creates the getters and setters
@Entity // creates the table using Hybernate
@Table(name = "doctor_appointment")
public class DoctorAppointment {
    @Id // creates the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointment_id;
    @Column(unique = true)
    private String unique_id;

    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor_id;
    
    @ManyToOne
    @JoinColumn(name = "clinic_id", nullable = false)
    private DoctorClinic clinic_id;

    @ManyToOne
    @JoinColumn(name = "subscriber_id", nullable = false)
    private Subscriber subscriber_id;

    @ManyToOne
    @JoinColumn(name = "pet_id", nullable = false)
    private Pets pet_id;

    private String appointment_date;
    private String appointment_time;
    private String status;
    private String created_on;
    private String updated_on;
    private String created_by;
    private String updated_by;
    private Long version;
}
