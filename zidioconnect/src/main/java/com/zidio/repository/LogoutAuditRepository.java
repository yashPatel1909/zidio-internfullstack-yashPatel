package com.zidio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zidio.entity.LogoutAudit;

public interface LogoutAuditRepository extends JpaRepository<LogoutAudit, Long> {
	
    boolean existsByToken(String token);

}

