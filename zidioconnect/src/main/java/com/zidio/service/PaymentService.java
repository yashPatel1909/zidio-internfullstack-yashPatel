package com.zidio.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidio.dto.PaymentDTO;
import com.zidio.entity.Payment;
import com.zidio.Enum.PaymentStatus;
import com.zidio.Enum.PaymentType;
import com.zidio.repository.PaymentRepository;

@Service
public class PaymentService {
	
	@Autowired 
	private PaymentRepository paymentRepository;
	
	public PaymentDTO makePayment(PaymentDTO dto) {
		Payment pay = new Payment();

		// DTO to Entity
		pay.setId(dto.id);
		pay.setUserId(dto.userId);
		pay.setPlanId(dto.planId);
		pay.setAmount(BigDecimal.valueOf(dto.amount));
		pay.setCurrency(dto.currency);
        pay.setPaymentType(dto.paymentType);   // already enum
        pay.setPaymentStatus(dto.paymentStatus); // already enum
		
		if (dto.paymentDate != null) {
			pay.setPaymentDate(LocalDateTime.ofInstant(dto.paymentDate.toInstant(), ZoneId.systemDefault()));
		} else {
			pay.setPaymentDate(LocalDateTime.now());
		}

		pay.setTransactionId(dto.transactionId);

		// Save and return updated DTO
		Payment saved = paymentRepository.save(pay);

		dto.id = saved.getId();
		dto.paymentDate = Date.from(saved.getPaymentDate().atZone(ZoneId.systemDefault()).toInstant());
        dto.paymentStatus = saved.getPaymentStatus(); // enum directly
		
		return dto;
	}
	
	public List<PaymentDTO> getAllPayments() {
		return paymentRepository.findAll().stream().map(p -> {
			PaymentDTO dto = new PaymentDTO();
			dto.id = p.getId();
			dto.planId = p.getPlanId();
			dto.userId = p.getUserId();
			dto.amount = p.getAmount().doubleValue();
			dto.currency = p.getCurrency();
            dto.paymentType = p.getPaymentType();   // enum directly
            dto.paymentStatus = p.getPaymentStatus(); // enum directly
			dto.transactionId = p.getTransactionId();
			dto.paymentDate = Date.from(p.getPaymentDate().atZone(ZoneId.systemDefault()).toInstant());
			return dto;
		}).collect(Collectors.toList());
	}
}
