package com.codeWithharry.controller;

import java.util.Map;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codeWithharry.entitie.User;
import com.codeWithharry.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/created")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User createdUser = this.userService.createUser(user);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }
    
    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOtp(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        
        try {
            String otp = userService.generateAndSendOtp(email);
            Map<String, String> response = new HashMap<>();
            response.put("message", "OTP sent successfully");
            
            // In production, do not return the OTP in the response
            // response.put("otp", otp);
            
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            Map<String, String> response = new HashMap<>();
            response.put("error", e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }
    
    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String otp = request.get("otp");
        
        boolean isVerified = userService.verifyOtp(email, otp);
        
        Map<String, Object> response = new HashMap<>();
        if (isVerified) {
            User user = userService.findUserByEmail(email);
            response.put("message", "OTP verified successfully");
            response.put("userId", user.getUid());
            response.put("name", user.getName());
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.put("error", "Invalid OTP or OTP expired");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }
}