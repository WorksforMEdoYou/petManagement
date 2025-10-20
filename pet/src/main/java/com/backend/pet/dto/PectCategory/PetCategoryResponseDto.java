package com.backend.pet.dto.PectCategory;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PetCategoryResponseDto {
    private String uniqueId;
    private String pet_type;
    private String message;
}
