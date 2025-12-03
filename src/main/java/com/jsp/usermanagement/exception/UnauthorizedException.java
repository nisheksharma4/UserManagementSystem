package com.jsp.usermanagement.exception;

import lombok.Data;

@Data
public class UnauthorizedException extends RuntimeException{
	
	private String message;
}
