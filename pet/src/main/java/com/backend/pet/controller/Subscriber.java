package com.backend.pet.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.pet.dto.ApiResponseDTO;
import com.backend.pet.dto.SubscriberDto.SubsciberByEmail;
import com.backend.pet.dto.SubscriberDto.SubscriberCreateDTO;
import com.backend.pet.dto.SubscriberDto.SubscriberUpdate;
import com.backend.pet.service.SubscriberService;
import com.backend.pet.util.ResponseUtil;

import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/subscriber")
@Tag(name="Subscriber", description = "Subscriber Management")
public class Subscriber {

    @Autowired
    SubscriberService subscriberService;

    // create subscriber
    @PostMapping("/create")
    public ApiResponseDTO<SubsciberByEmail> createSubscriber(@RequestBody SubscriberCreateDTO createDto){
        try{
            ApiResponseDTO<SubsciberByEmail> result = subscriberService.createSubscriber(createDto);
            return result;
        }
        catch(Exception e){
            return ResponseUtil.error("Error creating subscriber", "CREATE_ERROR", e.getMessage());
        }
    }
    
    @GetMapping("/{emailId}")
    public ApiResponseDTO<SubsciberByEmail> getSubscriberByEmailId(@RequestParam String emailId){
        try{
            ApiResponseDTO<SubsciberByEmail> result = subscriberService.getSubscriberByEmail(emailId);
            return result;
        }
        catch(Exception e){
            return ResponseUtil.error("Error fetching subscriber", "FETCH_ERROR", e.getMessage());
        }
    }

    @PutMapping("/update")
    public ApiResponseDTO<SubsciberByEmail> updateSubscriberByEmail(@RequestBody SubscriberUpdate updateSubs){
        try{
            ApiResponseDTO<SubsciberByEmail> result = subscriberService.updateSubscriber(updateSubs);
            return result;
        }
        catch(Exception e){
            return ResponseUtil.error("Error updating subscriber", "UPDATE_ERROR", e.getMessage());
        }
    }
}
