package com.backend.pet.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.pet.dto.ApiResponseDTO;
import com.backend.pet.dto.QualificationDto.QualificationByIdDto;
import com.backend.pet.dto.QualificationDto.QualificationCreateDto;
import com.backend.pet.dto.QualificationDto.QualificationUpdateDTO;
import com.backend.pet.service.QualificationService;
import com.backend.pet.model.Qualification;
import com.backend.pet.repository.QualificationRepo;
import com.backend.pet.util.ResponseUtil;

@Service
public class QualificationServiceImpl implements QualificationService {

    @Autowired
    private QualificationRepo repository;

    @Override
    public ApiResponseDTO<QualificationByIdDto> createQualification(QualificationCreateDto dto) {
        if (repository.existsByQualification_nameIgnoreCase(dto.getQualificationName())) {
            return ResponseUtil.error("Qualification already exists");
        }

        Qualification qualification = new Qualification();
        qualification.setUnique_id(UUID.randomUUID().toString());
        qualification.setQualification_name(dto.getQualificationName());
        qualification.setCreated_on(LocalDateTime.now().toString());
        qualification.setUpdated_on(LocalDateTime.now().toString());
        qualification.setVersion(0L);

        Qualification saved = repository.save(qualification);

        return ResponseUtil.success(new QualificationByIdDto(saved.getUnique_id(), saved.getQualification_name()));
    }

    @Override
    public ApiResponseDTO<QualificationByIdDto> updateQualification(QualificationUpdateDTO dto) {
        Qualification qualification = repository.findByUniqueId(dto.getUniqueId())
                .orElse(null);

        if (qualification == null) {
            return ResponseUtil.error("Qualification not found");
        }

        if (repository.existsByQualification_nameIgnoreCase(dto.getQualificationName())){
            return ResponseUtil.error("Qualification already exists");
        }

        qualification.setQualification_name(dto.getQualificationName());
        qualification.setUpdated_on(LocalDateTime.now().toString());
        qualification.setVersion(qualification.getVersion() + 1);

        Qualification updated = repository.save(qualification);

        return ResponseUtil.success(
                new QualificationByIdDto(updated.getUnique_id(), updated.getQualification_name())
        );
    }

    @Override
    public ApiResponseDTO<List<QualificationByIdDto>> getAllQualifications() {
        List<QualificationByIdDto> list = repository.findAll()
                .stream()
                .map(q -> new QualificationByIdDto(q.getUnique_id(), q.getQualification_name()))
                .collect(java.util.stream.Collectors.toList());
        return ResponseUtil.success(list);
    }

    @Override
    public ApiResponseDTO<QualificationByIdDto> getQualificationById(String id) {
        return repository.findByUniqueId(id)
                .map(q -> ResponseUtil.success(new QualificationByIdDto(q.getUnique_id(), q.getQualification_name())))
                .orElse(ResponseUtil.error("Qualification not found"));
    }

    @Override
    public ApiResponseDTO<QualificationByIdDto> suspendQualification(String id) {
        Qualification qualification = repository.findByUniqueId(id)
                .orElse(null);

        if (qualification == null) {
            return ResponseUtil.error("Qualification not found");
        }
        repository.delete(qualification);
        return ResponseUtil.success(
                new QualificationByIdDto(qualification.getUnique_id(), qualification.getQualification_name())
        );
    }

}
