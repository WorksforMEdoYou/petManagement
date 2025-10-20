package com.backend.pet.service;

import java.util.List;

import com.backend.pet.dto.ApiResponseDTO;
import com.backend.pet.dto.PectCategory.PetCategoryByIdDto;
import com.backend.pet.dto.PectCategory.PetCategoryCreateDto;
import com.backend.pet.dto.PectCategory.PetCategoryUpdateDto;

public interface PetCategoryService {
    ApiResponseDTO<List<PetCategoryByIdDto>> getAllPetCategory();
    ApiResponseDTO<PetCategoryByIdDto> getPetCategoryById(String id);
    ApiResponseDTO<PetCategoryByIdDto> createPetCategory(PetCategoryCreateDto createDto);
    ApiResponseDTO<PetCategoryByIdDto> updatePetCategory(PetCategoryUpdateDto updateDto);
    ApiResponseDTO<PetCategoryByIdDto> suspendPetCategory(String id);
}


