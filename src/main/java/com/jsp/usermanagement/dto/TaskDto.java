package com.jsp.usermanagement.dto;

import com.jsp.usermanagement.entity.TaskStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskDto {
	
	private int id;
	private String title;
	private String description;
	private TaskStatus status;
	private int assignedUserId;
	private String assignedUserEmail;
}
