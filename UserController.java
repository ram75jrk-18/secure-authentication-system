package com.example.week14.controller;

import com.example.week14.model.ApiResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @GetMapping("/profile")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ApiResponse profile(Authentication authentication) {
        return new ApiResponse("SUCCESS", "Secure user profile accessed by: " + authentication.getName());
    }
}
