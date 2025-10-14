package com.example.keycloakdemo.controller;

import com.example.keycloakdemo.dto.request.RegistrationRequest;
import com.example.keycloakdemo.dto.response.ApiResponse;
import com.example.keycloakdemo.service.KeycloakAdminService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/register")
public class RegistrationController {

    private final KeycloakAdminService keycloakAdminService;

    public RegistrationController(KeycloakAdminService keycloakAdminService) {
        this.keycloakAdminService = keycloakAdminService;
    }


    @PostMapping
    public ResponseEntity<ApiResponse> register(@RequestBody @Valid RegistrationRequest request) {
        String userId = keycloakAdminService.createUser(request);
        ApiResponse response = new ApiResponse(true, "User registered successfully", userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}