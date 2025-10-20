package com.backend.pet.dto.SubscriberDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubscriberUpdate {
    private String uniqueId;
    private String firstName;
    private String lastName;
    private String emailId;
    private Long mobile;
}
