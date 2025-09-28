package com.example.keycloakdemo.service;

import com.example.keycloakdemo.dto.UserRegistrationDto;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.ws.rs.core.Response;
import java.util.Collections;

@Service
public class KeycloakUserService {

    @Value("${keycloak.auth-server-url}")
    private String serverUrl;

    @Value("${keycloak.realm}")
    private String realm;

    @Value("${keycloak.resource}")
    private String clientId;

    @Value("${keycloak.credentials.secret}")
    private String clientSecret;

    private Keycloak getKeycloakAdmin() {
        return KeycloakBuilder.builder()
                .serverUrl(serverUrl)
                .realm("master")
                .clientId("admin-cli")
                .username("admin")
                .password("admin")
                .build();
    }

    public String registerUser(UserRegistrationDto userDto) {
        try {
            Keycloak keycloak = getKeycloakAdmin();

            UserRepresentation user = new UserRepresentation();
            user.setUsername(userDto.getUsername());
            user.setEmail(userDto.getEmail());
            user.setFirstName(userDto.getFirstName());
            user.setLastName(userDto.getLastName());
            user.setEnabled(true);
            user.setEmailVerified(true);

            CredentialRepresentation credential = new CredentialRepresentation();
            credential.setType(CredentialRepresentation.PASSWORD);
            credential.setValue(userDto.getPassword());
            credential.setTemporary(false);
            user.setCredentials(Collections.singletonList(credential));

            Response response = keycloak.realm(realm).users().create(user);

            if (response.getStatus() == 201) {
                String userId = response.getLocation().getPath()
                        .replaceAll(".*/([^/]+)$", "$1");

                assignRoleToUser(keycloak, userId, userDto.getRole());

                return "User registered successfully with role: " + userDto.getRole();
            } else {
                return "Failed to register user. Status: " + response.getStatus();
            }
        } catch (Exception e) {
            return "Error registering user: " + e.getMessage();
        }
    }

    private void assignRoleToUser(Keycloak keycloak, String userId, String roleName) {
        var realmResource = keycloak.realm(realm);
        var role = realmResource.roles().get(roleName).toRepresentation();

        realmResource.users().get(userId).roles().realmLevel()
                .add(Collections.singletonList(role));
    }
}