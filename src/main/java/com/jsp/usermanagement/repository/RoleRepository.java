package com.jsp.usermanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.usermanagement.entity.Role;

public interface RoleRepository  extends JpaRepository<Role, Integer>{
	
	Optional<Role> findByName(String name);
}
