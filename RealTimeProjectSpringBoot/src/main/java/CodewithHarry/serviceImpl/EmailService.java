package CodewithHarry.serviceImpl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Value("${app.base-url}")
    private String baseUrl;

    public void sendSimpleEmail(String to, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        mailSender.send(message);
    }

    public void sendHtmlEmail(String to, String subject, String htmlBody) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        
        helper.setFrom(fromEmail);
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(htmlBody, true);
        
        mailSender.send(message);
    }

    public void sendVerificationEmail(String to, String username, String token) throws MessagingException {
        String subject = "Email Verification - CodewithHarry Application";
        String verificationUrl = baseUrl + "/auth/verify-email?token=" + token;
        
        String htmlBody = buildVerificationEmailTemplate(username, verificationUrl);
        sendHtmlEmail(to, subject, htmlBody);
    }

    private String buildVerificationEmailTemplate(String username, String verificationUrl) {
        return "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "<style>" +
                "body { font-family: Arial, sans-serif; margin: 0; padding: 20px; background-color: #f4f4f4; }" +
                ".container { max-width: 600px; margin: 0 auto; background-color: white; padding: 40px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }" +
                ".header { text-align: center; color: #333; margin-bottom: 30px; }" +
                ".button { display: inline-block; padding: 12px 30px; background-color: #007bff; color: white; text-decoration: none; border-radius: 5px; margin: 20px 0; }" +
                ".button:hover { background-color: #0056b3; }" +
                ".footer { margin-top: 30px; text-align: center; color: #666; font-size: 14px; }" +
                "</style>" +
                "</head>" +
                "<body>" +
                "<div class='container'>" +
                "<div class='header'>" +
                "<h1>Welcome to CodewithHarry!</h1>" +
                "</div>" +
                "<p>Hello <strong>" + username + "</strong>,</p>" +
                "<p>Thank you for registering with CodewithHarry! To complete your registration, please verify your email address by clicking the button below:</p>" +
                "<div style='text-align: center;'>" +
                "<a href='" + verificationUrl + "' class='button'>Verify Email Address</a>" +
                "</div>" +
                "<p>If the button doesn't work, you can also copy and paste this link into your browser:</p>" +
                "<p style='word-break: break-all; color: #007bff;'>" + verificationUrl + "</p>" +
                "<p><strong>Important:</strong> This verification link will expire in 24 hours.</p>" +
                "<div class='footer'>" +
                "<p>If you didn't create an account with us, please ignore this email.</p>" +
                "<p>&copy; 2025 CodewithHarry. All rights reserved.</p>" +
                "</div>" +
                "</div>" +
                "</body>" +
                "</html>";
    }
}