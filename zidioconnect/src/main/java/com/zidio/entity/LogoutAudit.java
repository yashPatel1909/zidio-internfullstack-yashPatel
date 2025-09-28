package com.zidio.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "logout_audit")
public class LogoutAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userEmail;
    @Column(length = 1000)  
    private String token;

    private LocalDateTime logoutTime = LocalDateTime.now();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public LocalDateTime getLogoutTime() {
		return logoutTime;
	}

	public void setLogoutTime(LocalDateTime logoutTime) {
		this.logoutTime = logoutTime;
	}

	public LogoutAudit(Long id, String userEmail, String token, LocalDateTime logoutTime) {
		super();
		this.id = id;
		this.userEmail = userEmail;
		this.token = token;
		this.logoutTime = logoutTime;
	}

	public LogoutAudit() {
		super();
		// TODO Auto-generated constructor stub
	}

    
    
    
}
