package com.example.keycloakdemo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/public/hello")
    public String publicEndpoint() {
        System.out.println("Public endpoint accessed");
        return "This is a public endpoint accessible by anyone.";
    }

    @GetMapping("/admin/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminEndpoint() {
        System.out.println("Admin dashboard accessed");
        return "This is ADMIN endpoint. Only users with ADMIN role can access this.";
    }

    @GetMapping("/user/profile")
    @PreAuthorize("hasRole('USER')")
    public String userEndpoint() {
        System.out.println("User profile accessed");
        return "This is USER endpoint. Only users with USER role can access this.";
    }

    @GetMapping("/moderator/panel")
    @PreAuthorize("hasRole('MODERATOR')")
    public String moderatorEndpoint() {
        System.out.println("Moderator panel accessed");
        return "This is MODERATOR endpoint. Only users with MODERATOR role can access this.";
    }
}
