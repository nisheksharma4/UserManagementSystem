package com.jsp.usermanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jsp.usermanagement.dao.TaskDao;
import com.jsp.usermanagement.dao.UserDao;
import com.jsp.usermanagement.dto.CreateTaskRequest;
import com.jsp.usermanagement.dto.UpdateTaskRequest;
import com.jsp.usermanagement.entity.Task;
import com.jsp.usermanagement.entity.User;
import com.jsp.usermanagement.exception.NotFoundException;

import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class TaskService {
	
	private final TaskDao taskDao;
	private final UserDao userDao;
	
	public Task create(CreateTaskRequest createTaskRequest) {
		User user = userDao.findById(createTaskRequest.getUserId()).orElseThrow(() -> new NotFoundException("User with The Id: "+ createTaskRequest.getUserId() + ": Does Not Exist"));
		Task task = new Task(createTaskRequest.getTitle(), createTaskRequest.getDescription(), user);
		return taskDao.save(task);
	}
	
	public Task update(int id, UpdateTaskRequest updateTaskRequest) {
		Task task = taskDao.findById(id)
				.orElseThrow(() -> new NotFoundException("Task With the id "+id +" : Does not exist"));
		User user = userDao.findById(updateTaskRequest.getUserId()).orElseThrow(() -> new NotFoundException(
				"User with the Id : "+ updateTaskRequest.getUserId() + ": Does not Exist"));
		task.setUser(user);
		if(updateTaskRequest.getTitle() != null)
			task.setTitle(updateTaskRequest.getTitle());
		if(updateTaskRequest.getDescription() != null) 
			task.setDescription(updateTaskRequest.getDescription());
		
		
		if(updateTaskRequest.getStatus() != null) 
			task.setTaskStatus(updateTaskRequest.getStatus());
		
		return taskDao.save(task);
		
	}
	
	@Transactional(readOnly = true)
	public Task getById(int id) {
		return taskDao.findById(id).orElseThrow(()-> new NotFoundException("Task with the id : "+id+": Does not exists"));
	}
	
	@Transactional(readOnly=true)
	public List<Task> getAll(){
		return taskDao.findAll();
	}
	
	public List<Task> getByUser(int userId){
		User user = userDao.findById(userId)
				.orElseThrow(() -> new NotFoundException("User with the id : "+ userId +" :Does Not exist"));
		return taskDao.findByAssignedTo(user);
	}
	
	public void delete(int id) {
		if(taskDao.findById(id).isEmpty())
			throw new NotFoundException("Task with the id : "+ id + " : Does Not Exists");
		taskDao.deleteById(id);
	}
	
}
