package com.jsp.usermanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.usermanagement.entity.Task;
import com.jsp.usermanagement.entity.User;

public interface TaskRepository extends JpaRepository<Task, Integer>{
	
	List<Task> findByUser(User user);
}
