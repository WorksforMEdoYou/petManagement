package com.backend.pet.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.pet.dto.ApiResponseDTO;
import com.backend.pet.dto.PectCategory.PetCategoryByIdDto;
import com.backend.pet.dto.PectCategory.PetCategoryCreateDto;
import com.backend.pet.dto.PectCategory.PetCategoryUpdateDto;
import com.backend.pet.service.PetCategoryService;
import com.backend.pet.util.ResponseUtil;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/pet-categories")
@Tag(name = "Pet Categories", description = "APIs for managing pet categories")
public class PetCategoryController {
    @Autowired
    private PetCategoryService petCategoryService;

    @GetMapping("/dropdown")
    public ApiResponseDTO<List<PetCategoryByIdDto>> getAllPetCategoryForDropdown(){
        try{
            ApiResponseDTO<List<PetCategoryByIdDto>> result = petCategoryService.getAllPetCategory();
            return result;
        }catch(Exception e){
            return ResponseUtil.error("Error fetching pet categories", "FETCH_ERROR", e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ApiResponseDTO<PetCategoryByIdDto> getPetCategoryById(@PathVariable String id){
        try {
            ApiResponseDTO<PetCategoryByIdDto> result = petCategoryService.getPetCategoryById(id);
            return result;
        } catch (Exception e) {
            return ResponseUtil.error("Error fetching pet category", "FETCH_ERROR", e.getMessage());
        }
    }

    @PostMapping("/create")
    public ApiResponseDTO<PetCategoryByIdDto> createPetCategory(@RequestBody PetCategoryCreateDto createDto){
        try {
            ApiResponseDTO<PetCategoryByIdDto> result = petCategoryService.createPetCategory(createDto);
            return result;
        } catch (Exception e){
            return ResponseUtil.error("Error creating pet category", "CREATE_ERROR", e.getMessage());
        }
    }
        
    @PutMapping("/update")
    public ApiResponseDTO<PetCategoryByIdDto> updatePetCategory(@RequestBody PetCategoryUpdateDto updateDto){
        try {
            ApiResponseDTO<PetCategoryByIdDto> updatedPetCategory = petCategoryService.updatePetCategory(updateDto);
            return updatedPetCategory;
        } catch (Exception e) {
            return ResponseUtil.error("Error updating pet category", "UPDATE_ERROR", e.getMessage());
        }
    }

    @PutMapping("/suspend/{id}")
    public ApiResponseDTO<PetCategoryByIdDto> suspendPetCategory(@PathVariable String id){
        try {
            ApiResponseDTO<PetCategoryByIdDto> result = petCategoryService.suspendPetCategory(id);
            return result;
        } catch (Exception e) {
            return ResponseUtil.error("Error suspending pet category", "SUSPEND_ERROR", e.getMessage());
        }
    }
}
