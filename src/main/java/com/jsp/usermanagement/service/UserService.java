package com.jsp.usermanagement.service;

import java.util.DuplicateFormatFlagsException;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jsp.usermanagement.dao.RoleDao;
import com.jsp.usermanagement.dao.UserDao;
import com.jsp.usermanagement.dto.AssignRoleRequest;
import com.jsp.usermanagement.entity.Role;
import com.jsp.usermanagement.entity.User;
import com.jsp.usermanagement.exception.DuplicateException;
import com.jsp.usermanagement.exception.NotFoundException;


import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class UserService {
	
	private final UserDao userDao;
	private final RoleDao roleDao;
	private final PasswordEncoder passwordEncoder;
	
	public User createUser(User user) {
		//checking whether user with same email is present or not
		if(userDao.existsByEmail(user.getEmail()))
			throw new DuplicateFormatFlagsException("Email Already Exist");
		
		//encoding the password(which means password will not be stored directly it'll 
		//be store
		// in hashing format(encrypted fomat))
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		
		// checking whether the user at the time of passing his details whether he is 
		// entering
		// roles or not
		if(user.getRoles() != null && !user.getRoles().isEmpty()) {
			//create a new HashSet of Roles
			Set<Role> roles = new HashSet<>();
			//iterate the user.getRoles whatever the user is enteing in the json object
			// and store it in a variable
			for(Role role : user.getRoles()) {
				//here we're calling the roles.add() which means (Set.add()), for this we're
				//first checking whether
				// the role whatever the user is passing in the json is already present in the 
				// json or not by using findByName
				// of the roleDao() class, if not present then we're creating new Role with 
				//name, which is given by user and we're
				roles.add(roleDao.findByName(role.getName()).orElseGet(() -> roleDao.save(new Role(role.getName()))));
			}
			user.setRoles(roles);
		}
		
		return userDao.save(user);
	}
	
	@Transactional(readOnly = true)
	public List<User> getAll(){
		return userDao.findAll();
	}
	
	@Transactional(readOnly = true)
	public User getById(int id) {
		// return userDao.findById(id).orElseThrow(() -> new NotFoundException("User not found"));
		//Or
		
		Optional<User> optional = userDao.findById(id);
		if(optional.isPresent())
			return optional.get();
		throw new NotFoundException("User with the Id : "+ id+ " : Does Not Exists");
	}
	
	
	public User getByEmail(String email) {
		return userDao.findByEmail(email).orElseThrow(() -> new NotFoundException("User not found"));
	}
	
//	public User updateUser(int id, User user) {
//		User u = userDao.findById(id).orElseThrow(() -> new NotFoundException("User not found"));
//		if(user.getEmail() != null && !user.getEmail().equals(u.getEmail()) && userDao.existByEmail(user.getEmail()))
//			throw new DuplicateException("Email already exist");
//		if(user.getName() != null)
//			u.setName(user.getName());
//			
//		if(user.getEmail() != null)
//			u.setEmail(user.getEmail());
//		
//		return userDao.save(u);
//	}
	
	public User updateUser(int id, User user) {
		//checks whether the user with the passes id is present or not
		Optional<User> optional = userDao.findById(id);
		if(optional.isPresent()) {
			User use = optional.get();
			//only runs if:
			//A new email is provided (user.getEmail() != null).
			//The new Email is different from the current email(!user.getEmail().equals(use.getEmail())).
			//ANother user with the same email already exists in the DB (userDao.existsByEmail(user.getEmail())).
			if(user.getEmail() != null && !user.getEmail().equals(use.getEmail()) && userDao.existsByEmail(user.getEmail()))
				throw new DuplicateException("Email "+user.getEmail()+" already Exists");
			
			//if a new name is given -> update the user's name.
			if(user.getName() != null)
				use.setName(user.getName());
			//if a new email is given -> update the user's email.
			if(user.getEmail() != null)
				use.setEmail(user.getEmail());
			return userDao.save(use);
		}
		throw new NotFoundException("User with the id : "+user.getId()+ " : Does not exists");
	}
	
	public void deleteUser(int id) {
		if(userDao.findById(id).isEmpty())
			throw new NotFoundException("User not found");
		userDao.deleteById(id);
	}
	
	public User assignRoles(int id, AssignRoleRequest assignRoleRequest) {
		User u = getById(id); //fetch user from DB
		Set<Role> roles = new HashSet<>();
		Set<String> set = assignRoleRequest.getRoles();
		
		for(String role : set) {
			roles.add(roleDao.findByName(role).orElseGet(() -> roleDao.save(new Role(role))));
		}
		
		u.setRoles(roles); //update user's roles
		return userDao.save(u); // save uer with new roles
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
