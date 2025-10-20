package com.backend.pet.dto.PectCategory;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PetCategoryUpdateDto {
    private String uniqueId;
    private String pet_type;
}
