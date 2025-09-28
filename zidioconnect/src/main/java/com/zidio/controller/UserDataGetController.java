package com.zidio.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zidio.entity.User;
import com.zidio.security.JWTUtil;
import com.zidio.service.UserDataGetService;

@RestController
@RequestMapping("/api/usersdata")
public class UserDataGetController {

	@Autowired
	private JWTUtil jwtUtil;

	@Autowired
	private UserDataGetService userDtaGetService;
	 public UserDataGetController(UserDataGetService userDtaGetService) {
	        this.userDtaGetService = userDtaGetService;
	    }

	    // GET all users
	    @GetMapping
	    public ResponseEntity<List<User>> getAllUsers() {
	        List<User> users = userDtaGetService.getAllUsers();
	        return ResponseEntity.ok(users); // returns 200 OK
	    }
	    
	    // Check Token Expiry time
	    @GetMapping("/token/expiry")
	    public ResponseEntity<String> checkTokenExpiry(@RequestHeader("Authorization") String tokenHeader) {
	        String token = tokenHeader.replace("Bearer ", "");
	        Date expiry = jwtUtil.extractExpiration(token);
	        return ResponseEntity.ok("Token expires at: " + expiry.toString());
	    }
	    
	    

}
