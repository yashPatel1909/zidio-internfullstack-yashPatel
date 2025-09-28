package com.zidio.Enum;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Role {

	STUDENT,RECRUITER,ADMIN;
	
	    @JsonCreator
	    public static Role from(String role) {
	        return Role.valueOf(role.toUpperCase());
	    }
	  
}
