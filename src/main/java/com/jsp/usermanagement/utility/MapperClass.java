package com.jsp.usermanagement.utility;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.jsp.usermanagement.dto.TaskDto;
import com.jsp.usermanagement.dto.UserDto;
import com.jsp.usermanagement.entity.Task;
import com.jsp.usermanagement.entity.User;

@Component
public class MapperClass {
	//you don't want to return the raw user entity directly(because it might expose
//	sensitive data like password).
//	Instead, you return a DTO (Data Transfer Object) that contains only safe,
//	necessary fields (like id, name, email, roles).
	
	public UserDto mapUserDto(User user) {
		return new UserDto(user.getId(), user.getName(), user.getEmail(),
				user.getRoles().stream().map(role -> role.getName()).collect(Collectors.toSet()));
		
//		user.getRoles() : Gets all roles for this user. Example: [Role(id=1, name="ADMIN"), Role(id=2, name="USER")].
//		.stream() : Converts the Set<Roles> into a stream so we can process  each role,
//		Think of it  as a pipeline to transform data.
//	.map(role -> role.getName()) : For each Role, call getName(), Example: from 
//		[Role("ADMIN"), Role("USER")] -> ["ADMIN", "USER"].
//		.collect(Collectors.toSet()). Collects all the role names into a Set<String>.
//		Final otuput : Set.of("ADMIN", "USER").
	}
	
	public TaskDto mapTaskDto(Task task) {
		return new TaskDto(task.getId(), task.getTitle(), task.getDescription(), task.getTaskStatus(),
				task.getUser().getId(), task.getUser().getEmail());
	}
}
