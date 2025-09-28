package com.zidio.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.zidio.Enum.PaymentStatus;
import com.zidio.Enum.PaymentType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="payments")
public class Payment {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Automatically generate the ID
	private Long id;
	private Long userId;
	private Long planId;  // subscription
	
	private String transactionId;
	private BigDecimal amount;
	private String currency; // ruppees
	
	@Enumerated(EnumType.STRING)
	private PaymentStatus paymentStatus;
	
	
	@Enumerated(EnumType.STRING)
	private PaymentType paymentType;  // credit card, debit card any UPI
	private LocalDateTime paymentDate;
	public Payment() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Payment(Long id, Long userId, Long planId, String transactionId, BigDecimal amount, String currency,
			PaymentStatus paymentStatus, PaymentType paymentType, LocalDateTime paymentDate) {
		super();
		this.id = id;
		this.userId = userId;
		this.planId = planId;
		this.transactionId = transactionId;
		this.amount = amount;
		this.currency = currency;
		this.paymentStatus = paymentStatus;
		this.paymentType = paymentType;
		this.paymentDate = paymentDate;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getPlanId() {
		return planId;
	}
	public void setPlanId(Long planId) {
		this.planId = planId;
	}
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public PaymentStatus getPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(PaymentStatus paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
	public PaymentType getPaymentType() {
		return paymentType;
	}
	public void setPaymentType(PaymentType paymentType) {
		this.paymentType = paymentType;
	}
	public LocalDateTime getPaymentDate() {
		return paymentDate;
	}
	public void setPaymentDate(LocalDateTime paymentDate) {
		this.paymentDate = paymentDate;
	}
	
	
	
	
}
