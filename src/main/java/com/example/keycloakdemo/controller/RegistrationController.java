package com.example.keycloakdemo.controller;

import com.example.keycloakdemo.dto.UserRegistrationDto;
import com.example.keycloakdemo.service.KeycloakUserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class RegistrationController {

    private final KeycloakUserService keycloakUserService;

    public RegistrationController(KeycloakUserService keycloakUserService) {
        this.keycloakUserService = keycloakUserService;
    }

    @PostMapping("/register")
    public String registerUser(@Valid @RequestBody UserRegistrationDto userDto) {
        if (!isValidRole(userDto.getRole())) {
            return "Invalid role. Allowed roles: ADMIN, USER, MODERATOR";
        }

        return keycloakUserService.registerUser(userDto);
    }

    private boolean isValidRole(String role) {
        return role != null &&
                (role.equals("ADMIN") || role.equals("USER") || role.equals("MODERATOR"));
    }
}