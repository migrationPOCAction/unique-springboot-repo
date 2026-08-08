package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NewEndpointController {
    @GetMapping("/new-endpoint")
    public String newEndpoint() {
        return "This is a new endpoint!";
    }
}