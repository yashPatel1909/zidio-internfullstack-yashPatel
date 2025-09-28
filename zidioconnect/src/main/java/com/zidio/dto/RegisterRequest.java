package com.zidio.dto;
//Dto used for Api beuliding


import com.zidio.Enum.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class RegisterRequest {

	public String name;
	public String email;
	public String password;
	public Role role;
	public RegisterRequest(String name, String email, String password, Role role) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
	}
	public RegisterRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
