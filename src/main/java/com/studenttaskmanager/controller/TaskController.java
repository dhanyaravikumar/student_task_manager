package com.studenttaskmanager.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studenttaskmanager.dto.TaskRequest;
import com.studenttaskmanager.dto.TaskResponse;
import com.studenttaskmanager.entity.Task;
import com.studenttaskmanager.enums.Priority;
import com.studenttaskmanager.enums.TaskStatus;
import com.studenttaskmanager.mapper.TaskMapper;
import com.studenttaskmanager.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
	private final TaskService taskService;
	
	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}
	
	@PostMapping
	public ResponseEntity<TaskResponse> addTask(@Valid @RequestBody TaskRequest request) {
		Task task = TaskMapper.toEntity(request);
		Task savedTask = taskService.addTask(task);
		TaskResponse response = TaskMapper.toResponse(savedTask);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	@GetMapping
	public List<TaskResponse> getAllTasks(){
		List<Task> tasks = taskService.getAllTasks();
		return tasks.stream().map(TaskMapper:: toResponse).toList();
	}
	
	@GetMapping("/{id}")
	public TaskResponse getTaskById(@PathVariable Long id){
		Task task = taskService.getTaskById(id);
		TaskResponse response = TaskMapper.toResponse(task);
		return response;
	}
	
	
	@PutMapping("/{id}")
	public TaskResponse updateTask(@PathVariable Long id, @Valid @RequestBody TaskRequest request) {
		Task task = TaskMapper.toEntity(request);
		Task updatedTask = taskService.updateTask(id, task);
		TaskResponse response = TaskMapper.toResponse(updatedTask);
		return response;
	}
	
	@PatchMapping("/{id}/complete")
	public TaskResponse completeTask(@PathVariable Long id) {
		Task task =  taskService.completeTask(id);
		TaskResponse response = TaskMapper.toResponse(task);
		return response;
	}
	
	@DeleteMapping("/{id}")
	public String deleteTask(@PathVariable Long id) {
		taskService.deleteTask(id);
		return "Task deleted successfully";
	}
	
	@GetMapping("/status/{status}")
	public List<TaskResponse> getTasksByStatus(@PathVariable TaskStatus status){
		List<Task> tasks = taskService.getTasksByStatus(status);
		
		return tasks.stream().map(TaskMapper :: toResponse).toList();
	}
	
	public List<TaskResponse> getTasksByPriority(@PathVariable Priority priority){
		List<Task> tasks = taskService.getTasksByPriority(priority);
		return tasks.stream().map(TaskMapper::toResponse).toList();
	}
	
	@GetMapping("/sort/due-date")
	public List<TaskResponse> getTasksSortedByDueDate() {

	    List<Task> tasks = taskService.getTasksSortedByDueDate();

	    return tasks.stream()
	            .map(TaskMapper::toResponse)
	            .toList();
	}
}
