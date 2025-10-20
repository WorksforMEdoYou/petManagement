package com.backend.pet.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import com.backend.pet.dto.SpecializationDto.SpecializationByIdDto;
import com.backend.pet.dto.SpecializationDto.SpecializationCreateDTO;
import com.backend.pet.dto.SpecializationDto.SpecializationUpdateDTO;
import com.backend.pet.dto.ApiResponseDTO;
import com.backend.pet.service.SpecializationService;
import com.backend.pet.util.ResponseUtil;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/specialization")
@Tag(name = "Specialization", description = "Master Table for the specialization")
public class SpecializationController {

    @Autowired
    private SpecializationService specializationService;

    @GetMapping("/dropdown")
    public ApiResponseDTO<List<SpecializationByIdDto>> getAllSpecialization() {
        try {
            ApiResponseDTO<List<SpecializationByIdDto>> result = specializationService.getAllSpecializations();
            return result;
        } catch (Exception e) {
            return ResponseUtil.error("Error fetching specializations", "FETCH_ERROR", e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ApiResponseDTO<SpecializationByIdDto> getSpecializationById(@PathVariable String id) {
        try {
            ApiResponseDTO<SpecializationByIdDto> result = specializationService.getSpecializationById(id);
            return result;
        } catch (Exception e) {
            return ResponseUtil.error("Error fetching specialization", "FETCH_ERROR", e.getMessage());
        }
    }

    @PostMapping
    public ApiResponseDTO<SpecializationByIdDto> createSpecialization(@RequestBody SpecializationCreateDTO createDto) {
        try {
            ApiResponseDTO<SpecializationByIdDto> result = specializationService.createSpecialization(createDto);
            return result;
        } catch (Exception e) {
            return ResponseUtil.error("Error creating specialization", "CREATE_ERROR", e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ApiResponseDTO<SpecializationByIdDto> updateSpecialization(@RequestBody SpecializationUpdateDTO updateDto) {
        try {
            ApiResponseDTO<SpecializationByIdDto> result = specializationService.updateSpecialization(updateDto);
            return result;
        } catch (Exception e) {
            return ResponseUtil.error("Error updating specialization", "UPDATE_ERROR", e.getMessage());
        }
    }

    @PutMapping("/suspend/{id}")
    public ApiResponseDTO<SpecializationByIdDto> suspendSpecialization(@PathVariable String id) {
        try {
            ApiResponseDTO<SpecializationByIdDto> result = specializationService.suspendSpecialization(id);
            return result;
        } catch (Exception e) {
            return ResponseUtil.error("Error suspending specialization", "SUSPEND_ERROR", e.getMessage());
        }
    }
}