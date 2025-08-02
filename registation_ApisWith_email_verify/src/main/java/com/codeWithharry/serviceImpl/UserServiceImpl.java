package com.codeWithharry.serviceImpl;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codeWithharry.entitie.User;
import com.codeWithharry.repo.UserRepo;
import com.codeWithharry.service.EmailService;
import com.codeWithharry.service.UserService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;
    
    @Autowired
    private EmailService emailService;

    @Override
    public User createUser(User user) {
        // Set default values for new users
        user.setOtpVerified(false);
        User savedUser = this.userRepo.save(user);
        return savedUser;
    }
    
    @Override
    public User findUserByEmail(String email) {
        return userRepo.findByEmail(email);
    }
    
    @Override
    public String generateAndSendOtp(String email) {
        User user = findUserByEmail(email);
        
        if (user == null) {
            throw new RuntimeException("User not found with email: " + email);
        }
        
        // Generate 6-digit OTP
        String otp = generateRandomOtp();
        
        // Save OTP to user
        user.setOtp(otp);
        user.setOtpGeneratedTime(LocalDateTime.now());
        user.setOtpVerified(false);
        userRepo.save(user);
        
        // Send OTP via email
        emailService.sendOtpEmail(email, otp);
        
        return otp;
    }
    
    @Override
    public boolean verifyOtp(String email, String otp) {
        User user = findUserByEmail(email);
        
        if (user == null) {
            return false;
        }
        
        // Check if OTP is correct and not expired (5 minutes validity)
        if (user.getOtp() != null && 
            user.getOtp().equals(otp) && 
            user.getOtpGeneratedTime() != null &&
            LocalDateTime.now().isBefore(user.getOtpGeneratedTime().plusMinutes(5))) {
            
            user.setOtpVerified(true);
            userRepo.save(user);
            return true;
        }
        
        return false;
    }
    
    private String generateRandomOtp() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000); // 6-digit OTP
        return String.valueOf(otp);
    }
}