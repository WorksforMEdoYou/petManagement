package com.backend.pet.dto.PetDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PetResponseDTO {
    private String uniqueId;
    private Long subscriberId;
    private String petName;
    private int petAge;
    private String petCategory;
    private String petBreed;
}
