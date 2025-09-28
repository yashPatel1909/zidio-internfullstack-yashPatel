package com.zidio.dto;

import java.util.Date;

import com.zidio.Enum.PaymentStatus;
import com.zidio.Enum.PaymentType;

public class PaymentDTO {
	public Long id;
	public Long userId;
    public Long planId;
    public Double amount;
    public String currency;
    public PaymentType paymentType;
    public PaymentStatus paymentStatus;
    public Date paymentDate;
    public String transactionId;

    public PaymentDTO() {}

    public PaymentDTO(Long id, Long userId, Long planId, Double amount, String currency,
    		PaymentType paymentType, PaymentStatus paymentStatus, Date paymentDate, String transactionId) {
        this.id = id;
        this.userId = userId;
        this.planId = planId;
        this.amount = amount;
        this.currency = currency;
        this.paymentType = paymentType;
        this.paymentStatus = paymentStatus;
        this.paymentDate = paymentDate;
        this.transactionId = transactionId;
    }

}
