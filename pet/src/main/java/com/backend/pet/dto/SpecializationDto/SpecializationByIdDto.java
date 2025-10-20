package com.backend.pet.dto.SpecializationDto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SpecializationByIdDto {
    private String uniqueId;
    private String specializationName;
}
