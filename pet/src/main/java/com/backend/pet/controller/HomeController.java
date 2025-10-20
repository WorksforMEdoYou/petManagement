package com.backend.pet.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Home", description = "Basic welcome and information endpoints")
public class HomeController {

    @Operation(summary = "Welcome message", description = "Returns a welcome message for the pet clinic")
    @RequestMapping("/")
    public String greet(){
        return "Welcome to the pet clinic. where all your pet health taken care by us";
    }

    @Operation(summary = "About page", description = "Returns information about the pet clinic")
    @RequestMapping("/about")
    public String about(){
        return "This is the about page for the pet clinic";
    }
}
