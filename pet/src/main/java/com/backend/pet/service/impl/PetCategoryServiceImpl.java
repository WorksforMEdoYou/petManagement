package com.backend.pet.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.pet.dto.ApiResponseDTO;
import com.backend.pet.dto.PectCategory.PetCategoryByIdDto;
import com.backend.pet.dto.PectCategory.PetCategoryCreateDto;
import com.backend.pet.dto.PectCategory.PetCategoryUpdateDto;
import com.backend.pet.model.PetCategory;
import com.backend.pet.repository.PetCategoryRepo;
import com.backend.pet.service.PetCategoryService;
import com.backend.pet.util.ResponseUtil;

@Service
public class PetCategoryServiceImpl implements PetCategoryService{
    
    @Autowired
    private PetCategoryRepo repository;

    @Override
    public ApiResponseDTO<PetCategoryByIdDto> createPetCategory(PetCategoryCreateDto createdto) {
        // checking for the existnce of the pet category
        if (repository.existsByPet_typeIgnoreCase(createdto.getPet_type())){
            return ResponseUtil.error("Pet Category Allready Exists");
        }

        PetCategory petCategory = new PetCategory();
        petCategory.setUnique_id(UUID.randomUUID().toString());
        petCategory.setPet_type(createdto.getPet_type());
        petCategory.setCreated_on(LocalDateTime.now().toString());
        petCategory.setUpdated_on(LocalDateTime.now().toString());
        petCategory.setCreated_by("System");
        petCategory.setUpdated_by("System");
        petCategory.setVersion(0L);

        PetCategory saved = repository.save(petCategory);

        return ResponseUtil.success(new PetCategoryByIdDto(saved.getUnique_id(), saved.getPet_type()));
    }

    @Override
    public ApiResponseDTO<List<PetCategoryByIdDto>> getAllPetCategory() {
        List<PetCategory> categories = repository.findAll();
        List<PetCategoryByIdDto> dtos = categories.stream()
            .map(cat -> new PetCategoryByIdDto(cat.getUnique_id(), cat.getPet_type()))
            .collect(Collectors.toList());
        return ResponseUtil.success(dtos);
    }

    @Override
    public ApiResponseDTO<PetCategoryByIdDto> getPetCategoryById(String id) {
        Optional<PetCategory> optional = repository.findByUniqueId(id);
        if (optional.isPresent()) {
            PetCategory cat = optional.get();
            return ResponseUtil.success(new PetCategoryByIdDto(cat.getUnique_id(), cat.getPet_type()));
        } else {
            return ResponseUtil.error("Pet Category not found");
        }
    }

    @Override
    public ApiResponseDTO<PetCategoryByIdDto> updatePetCategory(PetCategoryUpdateDto updateDto) {
        Optional<PetCategory> optional = repository.findByUniqueId(updateDto.getUniqueId());
        if (optional.isPresent()) {
            PetCategory cat = optional.get();
            cat.setPet_type(updateDto.getPet_type());
            cat.setUpdated_on(LocalDateTime.now().toString());
            cat.setUpdated_by("System");
            cat.setVersion(cat.getVersion() + 1);
            PetCategory saved = repository.save(cat);
            return ResponseUtil.success(new PetCategoryByIdDto(saved.getUnique_id(), saved.getPet_type()));
        } else {
            return ResponseUtil.error("Pet Category not found");
        }
    }

    @Override
    public ApiResponseDTO<PetCategoryByIdDto> suspendPetCategory(String id) {
        Optional<PetCategory> optional = repository.findByUniqueId(id);
        if (optional.isPresent()) {
            PetCategory cat = optional.get();
            repository.delete(cat);
            return ResponseUtil.success(new PetCategoryByIdDto(cat.getUnique_id(), cat.getPet_type()));
        } else {
            return ResponseUtil.error("Pet Category not found");
        }
    }

}
