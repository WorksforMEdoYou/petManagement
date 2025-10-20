package com.backend.pet.service;

import java.util.List;

import com.backend.pet.dto.ApiResponseDTO;
import com.backend.pet.dto.SpecializationDto.SpecializationByIdDto;
import com.backend.pet.dto.SpecializationDto.SpecializationCreateDTO;
import com.backend.pet.dto.SpecializationDto.SpecializationUpdateDTO;

public interface SpecializationService {
    ApiResponseDTO<List<SpecializationByIdDto>> getAllSpecializations();
    ApiResponseDTO<SpecializationByIdDto> getSpecializationById(String id);
    ApiResponseDTO<SpecializationByIdDto> createSpecialization(SpecializationCreateDTO createDto);
    ApiResponseDTO<SpecializationByIdDto> updateSpecialization(SpecializationUpdateDTO updateDto);
    ApiResponseDTO<SpecializationByIdDto> suspendSpecialization(String id);
}
