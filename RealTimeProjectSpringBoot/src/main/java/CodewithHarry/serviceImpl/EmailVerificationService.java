package CodewithHarry.serviceImpl;


import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import CodewithHarry.entitie.EmailVerificationToken;
import CodewithHarry.entitie.User;
import CodewithHarry.exception.ResourceNotFoundException;
import CodewithHarry.repo.EmailVerificationTokenRepo;
import CodewithHarry.repo.UserRepo;
import jakarta.mail.MessagingException;

@Service
@Transactional
public class EmailVerificationService {

    @Autowired
    private EmailVerificationTokenRepo tokenRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private EmailService emailService;

    public void createVerificationToken(User user) throws MessagingException {
        // Delete any existing tokens for this user
        tokenRepo.deleteByUser(user);
        
        // Generate new token
        String token = UUID.randomUUID().toString();
        EmailVerificationToken verificationToken = new EmailVerificationToken(token, user);
        
        // Save token
        tokenRepo.save(verificationToken);
        
        // Send verification email
        emailService.sendVerificationEmail(user.getEmailId(), user.getUsername(), token);
    }

    public boolean verifyEmail(String token) {
        EmailVerificationToken verificationToken = tokenRepo.findByToken(token)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid verification token"));

        if (verificationToken.isUsed()) {
            throw new RuntimeException("Verification token has already been used");
        }

        if (verificationToken.isExpired()) {
            throw new RuntimeException("Verification token has expired");
        }

        // Mark token as used
        verificationToken.setUsed(true);
        tokenRepo.save(verificationToken);

        // Enable user account
        User user = verificationToken.getUser();
        user.setEmailVerified(true);
        user.setAccountEnabled(true);
        userRepo.save(user);

        return true;
    }

    public void resendVerificationEmail(String emailId) throws MessagingException {
        User user = userRepo.findByEmailId(emailId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + emailId));

        if (user.isEmailVerified()) {
            throw new RuntimeException("Email is already verified");
        }

        // Create and send new verification token
        createVerificationToken(user);
    }

    // Cleanup expired tokens (can be scheduled)
    public void cleanupExpiredTokens() {
        tokenRepo.deleteExpiredTokens(LocalDateTime.now());
    }
}