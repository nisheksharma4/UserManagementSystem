package com.jsp.usermanagement;

import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.jsp.usermanagement.entity.Role;
import com.jsp.usermanagement.entity.User;


@SpringBootApplication
public class UsermanagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(UsermanagementApplication.class, args);
	}
	
	//The below code needs to be uncommneted only when running the code for the first time ---But now after the data has as beeen asigned like Admin and all
	// if we again try to run keeping uncommented then duplicate exception will triger as the value has been already been 
	
//	@Bean
//	CommandLineRunner seed(RoleService roleService,UserService userService,TaskService taskService) {
//		return args->{
//			roleService.getOrCreate("ADMIN");
//			roleService.getOrCreate("MANAGER");
//			roleService.getOrCreate("USER");
//			
//			User admin = userService.createUser(new User("Admin", "admin@acme.com", "Admin@123", Set.of(new Role("ADMIN"))));
//		};
//	}

}