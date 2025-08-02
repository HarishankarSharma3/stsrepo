package com.codeWithharry.seviceImpl;

import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.codeWithharry.entities.User;
import com.codeWithharry.repo.UserRepository;
import com.codeWithharry.service.EmailService;


@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailService emailService;

    public void registerUser(String email, String password) {
        String hashedPassword = new BCryptPasswordEncoder().encode(password);
        String token = UUID.randomUUID().toString();

        User user = new User();
        user.setEmail(email);
        user.setPassword(hashedPassword);
        user.setVerificationToken(token);
        userRepository.save(user);

        emailService.sendVerificationEmail(email, token);
    }

    public boolean verifyUser(String token) {
        Optional<User> userOptional = userRepository.findByVerificationToken(token);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            user.setVerified(true);
            user.setVerificationToken(null);
            userRepository.save(user);
            return true;
        }
        return false;
    }
}
