package CodewithHarry.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import CodewithHarry.entitie.LoginRequest;
import CodewithHarry.entitie.User;
import CodewithHarry.service.UserServices;

@RestController
@RequestMapping("/auth")
public class LoginController {

    @Autowired
    private UserServices services;

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest loginReq) {
        try {
            User user = services.loginUser(loginReq.getUsername(), loginReq.getPassword());
            
            // Create a NEW instance of LoginResponse for success
            LoginResponse loginRes = new LoginResponse();
            loginRes.setUserId(user.getUserId());
            loginRes.setUsername(user.getUsername());
            loginRes.setFullName(user.getFullName());
            loginRes.setEmailId(user.getEmailId());
            loginRes.setMessage("Login successful");
            loginRes.setStatus("successful");
            
            return new ResponseEntity<>(loginRes, HttpStatus.OK);
        } catch (Exception e) {
            // Create a NEW instance of LoginResponse for error
            LoginResponse errorRes = new LoginResponse();
            errorRes.setMessage("Invalid username or password");
            errorRes.setStatus("Error");
            e.printStackTrace();
            
            return new ResponseEntity<>(errorRes, HttpStatus.UNAUTHORIZED);
        }
    }
    
    // Inner class for login response
    public static class LoginResponse {
        private Integer userId;
        private String username;
        private String fullName;
        private String emailId;
        private String message;
        private String status;
        
        // Getters and Setters
        public Integer getUserId() { return userId; }
        public void setUserId(Integer userId) { this.userId = userId; }
        
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        
        public String getFullName() { return fullName; }
        public void setFullName(String fullName) { this.fullName = fullName; }
        
        public String getEmailId() { return emailId; }
        public void setEmailId(String emailId) { this.emailId = emailId; }
        
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
        
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }
}