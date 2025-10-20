package com.backend.pet.dto.PetDto;

import io.micrometer.common.lang.Nullable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class PetUpdateDTO {
    private String uniqueId;
    private Long petCategoryId;
    private String petName;
    @Nullable
    private String petAge;
    @Nullable
    private String petBreed;
}
