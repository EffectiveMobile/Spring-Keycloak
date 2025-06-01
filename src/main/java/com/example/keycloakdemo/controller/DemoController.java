
package com.example.keycloakdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class DemoController {

    @GetMapping("/one")
    String oneEndpoint() {
        return "One";
    }

    @GetMapping("/two")
    String twoEndpoint() {
        return "Two";
    }

    @GetMapping("/three")
    String threeEndpoint() {
        return "Three";
    }
}
