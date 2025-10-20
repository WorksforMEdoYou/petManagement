package com.backend.pet.dto.PetDto;

import io.micrometer.common.lang.Nullable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PetCreateDTO {
    private Long petCategoryId;
    private Long subscriberId;
    private String petName;
    @Nullable
    private int petAge;
    @Nullable
    private String petBreed;
}
