package com.zidio.dto;

import java.time.LocalDate;

import com.zidio.Enum.PaidStatus;

import jakarta.persistence.Enumerated;

public class UserPaymentStatusDTO {
	
	public Long id;
	public Long planId;
	public Long userId;
	public LocalDate subscriptionStart;
	public LocalDate subscriptionEnd;
	@Enumerated
	public PaidStatus status;
	

	public UserPaymentStatusDTO() {}
	public UserPaymentStatusDTO(Long id,Long planId,Long userId,LocalDate subscriptionStart,LocalDate subscriptionEnd,PaidStatus status) {
		this.id=id;
		this.planId=planId;
		this.userId=userId;
		this.subscriptionStart=subscriptionStart;
		this.subscriptionEnd=subscriptionEnd;
		this.status=status;
		
	}

}