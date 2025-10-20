package com.backend.pet.dto.PectCategory;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PetCategoryByIdDto {
    private String uniqueId;
    private String petType;
}
