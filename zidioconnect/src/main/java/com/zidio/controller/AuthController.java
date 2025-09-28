package com.zidio.controller;

import com.zidio.dto.AuthResponse;
import com.zidio.dto.LoginRequest;
import com.zidio.dto.RegisterRequest;
import com.zidio.entity.EmailVerificationToken;
import com.zidio.entity.User;
import com.zidio.repository.EmailVerificationTokenRepository;
import com.zidio.repository.UserRepository;
import com.zidio.security.JWTUtil;
import com.zidio.service.AuthService;
import com.zidio.service.LogoutAuditService;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
    
    @Autowired
    private  JWTUtil jwtUtil;
    
    @Autowired
    private  LogoutAuditService logoutAuditService;
   
    @Autowired
    private EmailVerificationTokenRepository tokenRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    
    //@RequestBody → Converts JSON data into a RegisterRequest object.
  //ResponseEntity<T>→ The  will return a full HTTP response, not just the body.
 //    ResponseEntity.ok(...)
//         ->Purpose: Creates a 200 OK HTTP response with a body.
//         → Sends HTTP 200 status with the AuthResponse body.


    @PostMapping(value = "/register", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping(value = "/login", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/verify")
    public ResponseEntity<String> verifyUser(@RequestParam String token) {
        Optional<EmailVerificationToken> optional = tokenRepository.findByToken(token);
        if (optional.isPresent()) {
            User user = optional.get().getUser();
            user.setVerified(true);
            userRepository.save(user);
            return ResponseEntity.ok("Email verified successfully!");
        }
        return ResponseEntity.badRequest().body("Invalid or expired token.");
    }
    
    @GetMapping("/report-misuse")
    public ResponseEntity<String> reportMisuse(@RequestParam String email) {
//        Optional<User> user = userRepository.findByEmail(email);
        List<User> users = userRepository.findAllByEmail(email);
        if (!users.isEmpty()) {
            for (User user : users) {
            	System.out.println("Locked positioon");

            	}
            return ResponseEntity.ok("Account locked. We are investigating.");
        } else {
            return ResponseEntity.status(404).body("No such account.");
        }
    }

    @GetMapping("internal/count")
	public ResponseEntity<Long> countUsers(){
		return ResponseEntity.ok(userRepository.count());
		}
    



    
    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestHeader("Authorization") String token) {
        // Remove "Bearer " prefix if present
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        try {
            // Validate token before using
            if (!jwtUtil.validationToken(token)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid or expired token");
            }
            
            // Check if already logged out
            if (logoutAuditService.isAlreadyLoggedOut(token)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("You are already logged out");
            }

            // Use instance, not static
            String email = jwtUtil.extractUsername(token);

            // Call service via bean, not static         //  First logout : record it
            logoutAuditService.recordLogout(email, token);

            return ResponseEntity.ok("Logged out successfully. Please remove the token from client storage.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid token");
        }
    }
    
    
    
    @GetMapping("/resend-verification")
    public ResponseEntity<AuthResponse> resendVerification(@RequestParam String email) {
        return ResponseEntity.ok(authService.resendVerificationEmail(email));
    }

}
