package com.example.keycloakdemo.others;

public enum UserRoles {

    ADMIN("ADMIN"),
    USER("USER"),
    MODERATOR("MODERATOR");

    private String userRoles;

    UserRoles(String userRoles) {
        this.userRoles = userRoles;
    }

    public String getUserRoles() {
        return userRoles;
    }
}
