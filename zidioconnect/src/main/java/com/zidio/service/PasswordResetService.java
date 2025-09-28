package com.zidio.service;

import java.time.LocalDateTime;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.zidio.dto.EmailRequest;
import com.zidio.entity.PasswordResetToken;
import com.zidio.entity.User;
import com.zidio.repository.PasswordResetTokenRepository;
import com.zidio.repository.UserRepository;

@Service
public class PasswordResetService {
    @Autowired 
    private UserRepository userRepository;
    		
    @Autowired 
    private PasswordResetTokenRepository tokenRepository;
    
    @Autowired 
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private EmailService emailService;   //  inject email service


    public void createPasswordResetToken(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = UUID.randomUUID().toString();
        PasswordResetToken resetToken = new PasswordResetToken();
        resetToken.setToken(token);
        resetToken.setUser(user);
        resetToken.setExpiryDate(LocalDateTime.now().plusMinutes(30));

        tokenRepository.save(resetToken);
        
        // Build reset link
        String resetLink = "http://localhost:8080/auth/forgot-password?token=" + token;

        // Use your EmailService with EmailRequest DTO
        EmailRequest request = new EmailRequest();
        request.to = user.getEmail();
        request.subject = "Password Reset Request";
        request.body = "Hello " + user.getName() + ",\n\n" +
                       "Click the link below to reset your password:\n" + resetLink +
                       "\n\nThis link will expire in 30 minutes.\n\n" +
                       "If you did not request this, please ignore this email.";

        emailService.sendEmail(request);
        
       //  User clicks link → frontend shows reset form.
       //  They submit token + newPassword.
       //  Backend validates token, updates password.
       //  Send email (link: http://localhost:8080/reset-password?token=" + token)
    }

    public void resetPassword(String token, String newPassword) {
        PasswordResetToken resetToken = tokenRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid token"));

        if (resetToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Token expired");
        }

        User user = resetToken.getUser();
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        tokenRepository.delete(resetToken); // invalidate
    }
    
    

}
