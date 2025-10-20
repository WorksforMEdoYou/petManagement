package com.backend.pet.service;

import java.util.List;

import com.backend.pet.dto.ApiResponseDTO;
import com.backend.pet.dto.QualificationDto.QualificationByIdDto;
import com.backend.pet.dto.QualificationDto.QualificationCreateDto;
import com.backend.pet.dto.QualificationDto.QualificationUpdateDTO;

public interface QualificationService {
    ApiResponseDTO<List<QualificationByIdDto>> getAllQualifications();
    ApiResponseDTO<QualificationByIdDto> getQualificationById(String id);
    ApiResponseDTO<QualificationByIdDto> createQualification(QualificationCreateDto createDto);
    ApiResponseDTO<QualificationByIdDto> updateQualification(QualificationUpdateDTO updateDto);
    ApiResponseDTO<QualificationByIdDto> suspendQualification(String id);
}
