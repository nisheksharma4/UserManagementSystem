package com.jsp.usermanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {
 
	private String accessToken;
	private long expiresAt;
}
