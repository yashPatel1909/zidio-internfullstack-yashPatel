package com.zidio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.zidio.Enum.Role;
import com.zidio.dto.AuthResponse;
import com.zidio.dto.LoginRequest;
import com.zidio.dto.RegisterRequest;
import com.zidio.entity.AdminUser;
import com.zidio.entity.EmailVerificationToken;
import com.zidio.entity.Recruiter;
import com.zidio.entity.Student;
import com.zidio.entity.User;
import com.zidio.exception.EmailNotVerifiedException;
import com.zidio.exception.InvalidCredentialsException;
import com.zidio.repository.AdminUserRepository;
import com.zidio.repository.EmailVerificationTokenRepository;
import com.zidio.repository.RecruiterRepository;
import com.zidio.repository.StudentRepository;
import com.zidio.repository.UserRepository;
import com.zidio.security.JWTUtil;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
@Service
public class AuthService {

	    @Autowired
	    private UserRepository userRepository;

	    @Autowired
	    private PasswordEncoder passwordEncoder;
	    
	    @Autowired
	    private JWTUtil jwtUtil;
	    
	    @Autowired
	    private StudentRepository studentRepository;
	    
	    @Autowired
	    private RecruiterRepository recruiterRepository;
	  
	    
	    @Autowired
	    private AdminUserRepository adminUserRepository;
	      
	    @Autowired
	    private EmailVerificationTokenRepository tokenRepository;

	    @Autowired
	    private EmailVerify emailVerify;

	    public AuthResponse register(RegisterRequest request) {
	    	
	    	Optional<User> existingUserOpt = userRepository.findByEmail(request.email);

	        if (existingUserOpt.isPresent()) {
	            User existingUser = existingUserOpt.get();   // get email exist user all data
	            
	            if (existingUser.isVerified()) {
	                return new AuthResponse(null, "You are already registered. Please log in.");
	            } else {
	                return new AuthResponse(null, "You are already registered but your email is not verified. Please check your inbox.");
	            }
	        }
	    	    
	        User user = new User();
	        user.setName(request.name);
	        user.setEmail(request.email);
	        user.setPassword(passwordEncoder.encode(request.password));
	        user.setRole(request.role);
	        user.setVerified(false); // Mark as unverified

	        userRepository.save(user);

	        String token = UUID.randomUUID().toString();

	        emailVerify.sendVerificationEmail(user.getEmail(), token); // send email of user email id
	        
	        EmailVerificationToken vt = new EmailVerificationToken();
	        vt.setUser(user);
	        vt.setToken(token);
	        vt.setExpiryDate(LocalDateTime.now().plusMinutes(15)); // 15 min expiry

	        tokenRepository.save(vt); // SAVE IN DB
            
	        if (request.role == Role.STUDENT) {
	        	Student st = new Student();
	        	st.setUser(user);
	        	 st.setName(request.name);
	        	 st.setEmail(request.email);
	        	studentRepository.save(st);
	   	
	        }else if(request.role == Role.RECRUITER) {
	        	Recruiter rt = new Recruiter();
	        	rt.setUser(user);
	        	 rt.setName(request.name);
	        	 rt.setEmail(request.email);
	        	recruiterRepository.save(rt);
	        	
	        }else if(request.role == Role.ADMIN) {
	        	AdminUser admin = new AdminUser();
	        	admin.setUser(user);
	        	 admin.setName(request.name);
	        	 admin.setEmail(request.email);
	        	 admin.setRole(request.role);
	        	adminUserRepository.save(admin);		
	        }
	        
	        return new AuthResponse(null, "Registered! Please verify your email.");
	    }

	   

	    
	    public AuthResponse login(LoginRequest request) {
	        User user = userRepository.findByEmail(request.email)
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        if (!user.isVerified()) {
	        	
//	            throw new RuntimeException("Email not verified. Please check your inbox.");
	            throw new EmailNotVerifiedException("Email not verified. Please check your inbox.");

	        }

	        if (!passwordEncoder.matches(request.password, user.getPassword())) {
//	            throw new RuntimeException("Invalid credentials");
	            throw new InvalidCredentialsException("Invalid credentials");  // custom exception we make

	        }

	        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
	        return new AuthResponse(token, "Login successful");
	    }
	    
	    
	    public AuthResponse resendVerificationEmail(String email) {
	        User user = userRepository.findByEmail(email)
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        if (user.isVerified()) {
	            return new AuthResponse(null, "Your email is already verified. Please log in.");
	        }

	        //  Delete old token(s)
	        tokenRepository.deleteByUser(user);

	        // Create new token
	        String token = UUID.randomUUID().toString();
	        EmailVerificationToken verificationToken = new EmailVerificationToken();
	        verificationToken.setUser(user);
	        verificationToken.setToken(token);
	        verificationToken.setExpiryDate(LocalDateTime.now().plusMinutes(30));

	        tokenRepository.save(verificationToken);

	        emailVerify.sendVerificationEmail(user.getEmail(), token);

	        return new AuthResponse(null, "A new verification email has been sent. Please check your inbox.");
	    }

	    
}
