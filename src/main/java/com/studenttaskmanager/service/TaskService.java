package com.studenttaskmanager.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.studenttaskmanager.entity.Task;
import com.studenttaskmanager.repository.TaskRepository;

@Service
public class TaskService {
	private final TaskRepository taskRepository;
	
	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}
	
	public Task addTask(Task task) {
		return taskRepository.save(task);
	}
	
	public List<Task> getAllTasks(){
		return taskRepository.findAll();
	}
	
	public Optional<Task> getTaskById(Long id){
		return taskRepository.findById(id);
	}
	
	public Task updateTask(Long id, Task updatedTask) {

	    Task existingTask = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));

	    existingTask.setTaskTitle(updatedTask.getTaskTitle());
	    existingTask.setDescription(updatedTask.getDescription());
	    existingTask.setDueDate(updatedTask.getDueDate());
	    existingTask.setPriority(updatedTask.getPriority());
	    existingTask.setStatus(updatedTask.getStatus());

	    return taskRepository.save(existingTask);
	}
	
	public Task completeTask(Long id) {
		Task task = taskRepository.findById(id).orElseThrow(()-> new RuntimeException("Task not found"));
		task.setStatus("COMPLETED");
		return taskRepository.save(task);
	}
	
	public void deleteTask(Long id) {
		Task task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
		taskRepository.delete(task);
	}
}
