package com.backend.pet.service.impl;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.pet.dto.ApiResponseDTO;
import com.backend.pet.dto.SubscriberDto.SubsciberByEmail;
import com.backend.pet.dto.SubscriberDto.SubscriberCreateDTO;
import com.backend.pet.dto.SubscriberDto.SubscriberUpdate;
import com.backend.pet.model.Subscriber;
import com.backend.pet.repository.SubscriberRepo;
import com.backend.pet.service.SubscriberService;
import com.backend.pet.util.ResponseUtil;

@Service
public class SubscriberServiceImpl implements SubscriberService  {
    @Autowired
    private SubscriberRepo subscriberRepo;

    /*
     * Create the subscriber
     */
    @Override
    public ApiResponseDTO<SubsciberByEmail> createSubscriber(SubscriberCreateDTO createDto){
        // cherck wether the subscriber is allready present based on the emailID
        if(subscriberRepo.findByEmail(createDto.getEmailId()).isPresent()){
            return ResponseUtil.error("Subscriber already exists");
        }
        Subscriber subscriber = new Subscriber();
        subscriber.setUnique_id(UUID.randomUUID().toString());
        subscriber.setFirst_name(createDto.getFirstName());
        subscriber.setLast_name(createDto.getLastName() != null ? createDto.getLastName() : "");
        subscriber.setEmail_id(createDto.getEmailId());
        subscriber.setMobile(createDto.getMobile());
        subscriber.setCreated_on(LocalDateTime.now().toString());
        subscriber.setUpdated_on(LocalDateTime.now().toString());
        subscriber.setUpdated_by("system");
        subscriber.setCreated_by("system");
        subscriber.setVersion(0L);

        //saving to the db 
        Subscriber saved  = subscriberRepo.save(subscriber);
        
        // resposne
        return ResponseUtil.success(new SubsciberByEmail(saved.getUnique_id(), saved.getFirst_name(), saved.getLast_name(), saved.getEmail_id(), saved.getMobile()));
    }

    @Override
    public ApiResponseDTO<SubsciberByEmail> getSubscriberByEmail(String email){
        return subscriberRepo.findByEmail(email)
            .map(subscriber -> ResponseUtil.success(new SubsciberByEmail(subscriber.getUnique_id(), subscriber.getFirst_name(), subscriber.getLast_name(), subscriber.getEmail_id(), subscriber.getMobile())))
            .orElse(ResponseUtil.error("Subscriber not found"));
    }

    @Override
    public ApiResponseDTO<SubsciberByEmail> updateSubscriber(SubscriberUpdate updateDto){
        Subscriber subscriber = subscriberRepo.findByEmail(updateDto.getEmailId())
            .orElse(null);
        
        if(subscriber == null){
            return ResponseUtil.error("Subscriber not found");
        }

        // update the fields
        if(updateDto.getFirstName() != null && !updateDto.getFirstName().isEmpty()){
            subscriber.setFirst_name(updateDto.getFirstName());
        }
        if(updateDto.getLastName() != null && !updateDto.getLastName().isEmpty()){
            subscriber.setLast_name(updateDto.getLastName());
        }
        if(updateDto.getMobile() != null){
            subscriber.setMobile(updateDto.getMobile());
        }
        subscriber.setUpdated_on(LocalDateTime.now().toString());
        subscriber.setUpdated_by("system");
        subscriber.setVersion(subscriber.getVersion() + 1);
        
        Subscriber updated = subscriberRepo.save(subscriber);

        return ResponseUtil.success(new SubsciberByEmail(updated.getUnique_id(), updated.getFirst_name(), updated.getLast_name(), updated.getEmail_id(), updated.getMobile()));
    }
}
