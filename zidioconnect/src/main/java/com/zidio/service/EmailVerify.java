package com.zidio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailVerify {

	    @Autowired
	    private JavaMailSender mailSender;

	    public void sendVerificationEmail(String toEmail, String token) {
	        String subject = "Verify your email";
//	        String body = "Click the link to verify: http://localhost:8889/api/auth/verify?token=" + token;
            String verificationUrl = "http://localhost:8080/api/auth/verify?token=" + token;
            String reportMisuseUrl = "http://localhost:8080/api/auth/report-misuse?email=" + toEmail;
            
	        String body = "Hi,\n\n" +
	                "Someone used this email to register on our platform ZidioConnect.\n\n" +
	                "👉 To verify your email, click the link below:\n" +
	                verificationUrl + "\n\n" +
	                "⚠️ If you did NOT request this, click below to report misuse:\n" +
	                reportMisuseUrl + "\n\n" +
	                "Thank you,\nZidioConnect Team";
	        
	        SimpleMailMessage message = new SimpleMailMessage();
	        message.setTo(toEmail);
	        message.setSubject(subject);
	        message.setText(body);

	        mailSender.send(message);
	    }
}
