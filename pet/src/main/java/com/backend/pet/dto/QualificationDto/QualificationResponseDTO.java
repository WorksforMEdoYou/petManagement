package com.backend.pet.dto.QualificationDto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class QualificationResponseDTO {
    private String uniqueId;
    private String qualificationName;
    private String message;
}
