package com.codeWithharry.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);

    @Autowired
    private JavaMailSender javaMailSender;
    
    public void sendOtpEmail(String email, String otp) {
        try {
            logger.info("Sending OTP email to: {}", email);
            
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(email);
            message.setSubject("Your OTP for Login");
            message.setText("Your OTP is: " + otp + ". It is valid for 5 minutes.");
            
            javaMailSender.send(message);
            
            logger.info("OTP email sent successfully");
        } catch (Exception e) {
            logger.error("Failed to send OTP email", e);
            throw new RuntimeException("Failed to send OTP email: " + e.getMessage(), e);
        }
    }
}