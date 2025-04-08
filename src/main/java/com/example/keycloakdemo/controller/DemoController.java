
package com.example.keycloakdemo.controller;

import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@Log4j2
public class DemoController {

    @GetMapping("/public")
    public String publicEndpoint() {
        log.info("Public endpoint was called");
        return "This is a public endpoint accessible by anyone.";
    }

    @GetMapping("/protected")
    public String protectedEndpoint() {
        log.info("Protected endpoint was called");
        return "This is a protected endpoint accessible only by authenticated users.";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        log.info("Admin endpoint was called");
        return "This is admin endpoint accessible only by admins";
    }

    @GetMapping("/user")
    public String userEndpoint() {
        log.info("User endpoint was called");
        return "This is user endpoint accessible only by users";
    }

    @GetMapping("/moderator")
    public String moderatorEndpoint() {
        log.info("Moderator endpoint was called");
        return "This is moderator endpoint accessible only by moderators";
    }
}
