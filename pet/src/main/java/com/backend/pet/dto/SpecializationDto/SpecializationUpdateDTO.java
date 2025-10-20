package com.backend.pet.dto.SpecializationDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SpecializationUpdateDTO {
    private String specializationName;
    private String uniqueId;
}
