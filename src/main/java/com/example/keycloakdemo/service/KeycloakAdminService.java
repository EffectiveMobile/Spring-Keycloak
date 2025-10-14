package com.example.keycloakdemo.service;

import com.example.keycloakdemo.dto.request.RegistrationRequest;

public interface KeycloakAdminService {
    String createUser(RegistrationRequest request);
}
