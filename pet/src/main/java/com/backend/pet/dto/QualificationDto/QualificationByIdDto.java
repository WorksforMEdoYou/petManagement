package com.backend.pet.dto.QualificationDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class QualificationByIdDto {
    private String uniqueId;
    private String qualificationName;
}
