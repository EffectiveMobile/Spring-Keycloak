
package com.example.keycloakdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "This is a public endpoint accessible by anyone.";
    }

    @GetMapping("/protected")
    public String protectedEndpoint() {
        return "This is a protected endpoint accessible only by authenticated users.";
    }

    @GetMapping("/admin")
    public String admin() {
        System.out.println("Admin endpoint hit");
        return "Hello, Admin!";
    }

    @GetMapping("/user")
    public String user() {
        System.out.println("User endpoint hit");
        return "Hello, User!";
    }

    @GetMapping("/moderator")
    public String moderator() {
        System.out.println("Moderator endpoint hit");
        return "Hello, Moderator!";
    }
}
