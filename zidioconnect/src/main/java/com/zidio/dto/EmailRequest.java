package com.zidio.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmailRequest {

	public String to;
	public String subject;
	public String body;
	public EmailRequest(String to, String subject, String body) {
		this.to = to;
		this.subject = subject;
		this.body = body;
	}
	public EmailRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}
