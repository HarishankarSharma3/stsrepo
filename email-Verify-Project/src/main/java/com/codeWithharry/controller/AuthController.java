package com.codeWithharry.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.codeWithharry.seviceImpl.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody Map<String, String> request) {
        authService.registerUser(request.get("email"), request.get("password"));
        return ResponseEntity.ok("Registration successful. Check your email for verification.");
    }

    @GetMapping("/verify")
    public ResponseEntity<String> verifyUser(@RequestParam String token) {
        if (authService.verifyUser(token)) {
            return ResponseEntity.ok("Email verification successful. You can now log in.");
        } else {
            return ResponseEntity.badRequest().body("Invalid or expired token.");
        }
    }
}

