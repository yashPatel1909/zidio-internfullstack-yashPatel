package com.zidio.Enum;

public enum PaymentStatus {

	    CREATED,    // Payment object created but not authorized
	    AUTHORIZED, // Payment authorized by user but not captured yet
	    CAPTURED,   // Payment successful
	    FAILED,     // Payment failed
	    REFUNDED,   // Payment refunded
	    PENDING,     // Awaiting completion
	    SUCCESS
}
