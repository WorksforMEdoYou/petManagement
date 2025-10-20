package com.backend.pet.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

@AllArgsConstructor  // creates the constructor
@NoArgsConstructor  // creates the default constructor
@Data   // creates the getters and setters
@Entity // creates the table using hybernate
@Table(name = "subscriber")
@Schema(description = "Subscriber entity representing a subscriber in the system")
public class Subscriber {
    @Id // creates the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long subscriber_id;
    @Column(unique = true)
    private String unique_id;
    private String first_name;
    private String last_name;
    private String email_id;
    private Long mobile;
    private String created_on;
    private String updated_on;
    private String created_by;
    private String updated_by;
    private Long version;
}

