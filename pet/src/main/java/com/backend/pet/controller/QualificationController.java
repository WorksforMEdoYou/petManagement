package com.backend.pet.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.pet.dto.ApiResponseDTO;
import com.backend.pet.dto.QualificationDto.QualificationByIdDto;
import com.backend.pet.dto.QualificationDto.QualificationCreateDto;
import com.backend.pet.dto.QualificationDto.QualificationUpdateDTO;
import com.backend.pet.service.QualificationService;
import com.backend.pet.util.ResponseUtil;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/qualifications")
@Tag(name = "Qualification Management", description = "APIs for managing qualifications")
public class QualificationController {

    @Autowired
    private QualificationService qualificationService;

    @GetMapping("/dropdown")
    public ApiResponseDTO<List<QualificationByIdDto>> getQualificationsForDropdown() {
        try {
            ApiResponseDTO<List<QualificationByIdDto>> result = qualificationService.getAllQualifications();
            return result;
        } catch (Exception e) {
            return ResponseUtil.error("Error fetching qualifications", "FETCH_ERROR", e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ApiResponseDTO<QualificationByIdDto> getQualificationById(@PathVariable String id) {
        try {
            ApiResponseDTO<QualificationByIdDto> result = qualificationService.getQualificationById(id);
            return result;
        } catch (Exception e) {
            return ResponseUtil.error("Error fetching qualification", "FETCH_ERROR", e.getMessage());
        }
    }

    @PostMapping("/create")
    public ApiResponseDTO<QualificationByIdDto> createQualification(@RequestBody QualificationCreateDto createDto) {
        try {
            ApiResponseDTO<QualificationByIdDto> result = qualificationService.createQualification(createDto);
            return result;
        } catch (Exception e) {
            return ResponseUtil.error("Error creating qualification", "CREATE_ERROR", e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ApiResponseDTO<QualificationByIdDto> updateQualification(@RequestBody QualificationUpdateDTO updateDto) {
        try {
            ApiResponseDTO<QualificationByIdDto> result = qualificationService.updateQualification(updateDto);
            return result;
        } catch (Exception e) {
            return ResponseUtil.error("Error updating qualification", "UPDATE_ERROR", e.getMessage());
        }
    }

    @PutMapping("/suspend/{id}")
    public ApiResponseDTO<QualificationByIdDto> suspendQualification(@PathVariable String id) {
        try {
            ApiResponseDTO<QualificationByIdDto> result = qualificationService.suspendQualification(id);
            return result;
        } catch (Exception e) {
            return ResponseUtil.error("Error updating qualification", "UPDATE_ERROR", e.getMessage());
        }
    }
}
