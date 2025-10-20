package com.backend.pet.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@AllArgsConstructor  // creates the constructor
@NoArgsConstructor  // creates the default constructor
@Data   // creates the getters and setters
@Entity // creates the table using hybernate
@Table(name = "prescription")
public class Prescription {
    @Id // creates the id for the table
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long prescription_id;
    @Column(unique = true)
    private String unique_id;

    @ManyToOne
    @JoinColumn(name = "appointment_id", nullable = false)
    private DoctorAppointment appointment_id;

    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor_id;

    @ManyToOne
    @JoinColumn(name = "subscriber_id", nullable = false)
    private Subscriber subscriber_id;

    @ManyToOne
    @JoinColumn(name = "pet_id", nullable = false)
    private Pets pet_id;

    private String temperature;
    private String respiration;
    private String heart_rate;
    private String mucous_membranes;
    private String cpillary_refill_time;
    private String hydration_status;
    private String prescription_date;
    private String created_on;
    private String updated_on;
    private String created_by;
    private String updated_by;
    private Long version;
}