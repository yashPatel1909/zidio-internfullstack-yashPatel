package com.zidio.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidio.entity.LogoutAudit;

import com.zidio.repository.LogoutAuditRepository;

@Service
public class LogoutAuditService {

    @Autowired
    private LogoutAuditRepository logoutAuditRepository;

    public void recordLogout(String email, String token) {
        LogoutAudit audit = new LogoutAudit();
        audit.setUserEmail(email);
        audit.setToken(token);
        audit.setLogoutTime(LocalDateTime.now());
        logoutAuditRepository.save(audit);
    }
    
    public boolean isAlreadyLoggedOut(String token) {
        return logoutAuditRepository.existsByToken(token);
    }

}
