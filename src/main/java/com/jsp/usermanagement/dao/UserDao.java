package com.jsp.usermanagement.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jsp.usermanagement.entity.User;
import com.jsp.usermanagement.repository.UserRepository;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class UserDao {
	
	@Autowired
	private final UserRepository userRepository;
	
	public User save(User user) {
		return userRepository.save(user);
	}
	
	public Optional<User> findById(int id){
		return userRepository.findById(id);
	}

	public Optional<User> findByEmail(String Email){
		return userRepository.findByEmail(Email);
	}
	
	public boolean existsByEmail(String email) {
		return userRepository.existsByEmail(email);
	}
	
	public List<User> findAll() {
		return userRepository.findAll();
	}
	
	public void deleteById(int id) {
		userRepository.deleteById(id);
	}
}
