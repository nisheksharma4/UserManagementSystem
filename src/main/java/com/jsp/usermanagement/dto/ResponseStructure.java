package com.jsp.usermanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ResponseStructure<T> {
	
	private int statusCode;
	private int message;
	private T t;
}
