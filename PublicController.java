package com.example.week14.controller;

import com.example.week14.model.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public")
public class PublicController {
    @GetMapping("/status")
    public ApiResponse status() {
        return new ApiResponse("OK", "Public endpoint is available. Protected APIs require OAuth2 access token.");
    }
}
