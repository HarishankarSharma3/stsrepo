package com.codeWithharry.service;

import com.codeWithharry.entitie.User;

public interface UserService {
    User createUser(User user);
    String generateAndSendOtp(String email);
    boolean verifyOtp(String email, String otp);
    User findUserByEmail(String email);
}