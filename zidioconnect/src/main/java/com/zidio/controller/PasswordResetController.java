package com.zidio.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zidio.dto.ResetPasswordRequestDTO;
import com.zidio.service.PasswordResetService;

@RestController
@RequestMapping("/auth")
public class PasswordResetController {
    @Autowired 
    private PasswordResetService passwordResetService;

    // Here this controller still expects @RequestParam, so Spring is looking for ?token=...&newPassword=... in query parameters or form-data, not JSON.
    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestParam String email) {
        passwordResetService.createPasswordResetToken(email);                // on forgot password link click on this url execute and sends email and pass token in that email and also open Form for new passowrd enter 
        return ResponseEntity.ok("Password reset link sent to email");
    }
    
    
    // keep both options (query param + JSON),   

    
    @PostMapping("/reset-password")   // for json make Dto and use request body
    public ResponseEntity<String> resetPassword(@RequestBody ResetPasswordRequestDTO request) {  // here upon new passowrd submition on this   url  // at this time email in token comes we use that token and new password enter after thate email token delted  auto matically  
        passwordResetService.resetPassword(request.getToken(), request.getNewPassword());
        return ResponseEntity.ok("Password reset successful");
    }
    

}
