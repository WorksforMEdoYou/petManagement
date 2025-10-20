package com.backend.pet.service.impl;

import com.backend.pet.dto.ApiResponseDTO;
import com.backend.pet.dto.SpecializationDto.SpecializationByIdDto;
import com.backend.pet.dto.SpecializationDto.SpecializationCreateDTO;
import com.backend.pet.dto.SpecializationDto.SpecializationUpdateDTO;
import com.backend.pet.model.Specialization;
import com.backend.pet.repository.SpecializationRepo;
import com.backend.pet.service.SpecializationService;
import com.backend.pet.util.ResponseUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class SpecializationServiceImpl implements SpecializationService {

    @Autowired
    private SpecializationRepo repository;

    /*
     * Create a new specialization
     */

    @Override
    public ApiResponseDTO<SpecializationByIdDto> createSpecialization(SpecializationCreateDTO dto) {
        if (repository.existsBySpecialization_nameIgnoreCase(dto.getSpecializationName())) {
            return ResponseUtil.error("Specialization already exists");
        }

        Specialization specialization = new Specialization();
        specialization.setUnique_id(UUID.randomUUID().toString());
        specialization.setSpecialization_name(dto.getSpecializationName());
        specialization.setCreated_on(LocalDateTime.now().toString());
        specialization.setUpdated_on(LocalDateTime.now().toString());
        specialization.setVersion(0L);

        Specialization saved = repository.save(specialization);

        return ResponseUtil.success(new SpecializationByIdDto(saved.getUnique_id(), saved.getSpecialization_name()));
    }

    /*
     * Update an existing specialization
     */

    @Override
    public ApiResponseDTO<SpecializationByIdDto> updateSpecialization(SpecializationUpdateDTO dto) {
        Specialization specialization = repository.findByUniqueId(dto.getUniqueId())
                .orElse(null);

        if (specialization == null) {
            return ResponseUtil.error("Specialization not found");
        }

        if (repository.existsBySpecialization_nameIgnoreCase(dto.getSpecializationName())) {
            return ResponseUtil.error("Specialization already exists");
        }

        specialization.setSpecialization_name(dto.getSpecializationName());
        specialization.setUpdated_on(LocalDateTime.now().toString());
        specialization.setVersion(specialization.getVersion() + 1);

        Specialization updated = repository.save(specialization);

        return ResponseUtil.success(
                new SpecializationByIdDto(updated.getUnique_id(), updated.getSpecialization_name())
        );
    }

    /*
     * Specialization list
     */
    @Override
    public ApiResponseDTO<List<SpecializationByIdDto>> getAllSpecializations() {
        List<SpecializationByIdDto> list = repository.findAll()
                .stream()
                .map(s -> new SpecializationByIdDto(s.getUnique_id(), s.getSpecialization_name()))
                .collect(Collectors.toList());
        return ResponseUtil.success(list);
    }

    /*
     * Get specialization by unique id
     */

    @Override
    public ApiResponseDTO<SpecializationByIdDto> getSpecializationById(String id) {
        return repository.findByUniqueId(id)
                .map(s -> ResponseUtil.success(new SpecializationByIdDto(s.getUnique_id(), s.getSpecialization_name())))
                .orElse(ResponseUtil.error("Specialization not found"));
    }

    /*
     * Suspend a specialization
     */
    @Override
    public ApiResponseDTO<SpecializationByIdDto> suspendSpecialization(String id) {
        Specialization specialization = repository.findByUniqueId(id).orElse(null);
        if (specialization == null) {
            return ResponseUtil.error("Specialization not found");
        }
        repository.delete(specialization);
        return ResponseUtil.success(
                new SpecializationByIdDto(specialization.getUnique_id(), specialization.getSpecialization_name())
        );
    }
}
