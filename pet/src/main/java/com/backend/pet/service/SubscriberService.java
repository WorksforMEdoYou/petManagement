package com.backend.pet.service;

import com.backend.pet.dto.ApiResponseDTO;
import com.backend.pet.dto.SubscriberDto.SubsciberByEmail;
import com.backend.pet.dto.SubscriberDto.SubscriberCreateDTO;
import com.backend.pet.dto.SubscriberDto.SubscriberUpdate;

public interface SubscriberService {
    ApiResponseDTO<SubsciberByEmail> getSubscriberByEmail(String email);
    ApiResponseDTO<SubsciberByEmail> createSubscriber(SubscriberCreateDTO createDTO);
    ApiResponseDTO<SubsciberByEmail> updateSubscriber(SubscriberUpdate updateDTO);
} 