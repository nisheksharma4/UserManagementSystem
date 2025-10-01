package com.jsp.usermanagement.dao;

import java.util.Optional;

import com.jsp.usermanagement.entity.User;
import com.jsp.usermanagement.repository.UserRepository;

import lombok.AllArgsConstructor;


@AllArgsConstructor
public class UserDao {
	
	private final UserRepository userRepository;

	public Optional<User> findByEmail(String Email){
		return userRepository.findByEmail(Email);
	}
}
