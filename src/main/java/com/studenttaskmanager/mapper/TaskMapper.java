package com.studenttaskmanager.mapper;

import com.studenttaskmanager.dto.TaskRequest;
import com.studenttaskmanager.dto.TaskResponse;
import com.studenttaskmanager.entity.Task;
import com.studenttaskmanager.enums.Priority;
import com.studenttaskmanager.enums.TaskStatus;

public class TaskMapper {
	public static Task toEntity(TaskRequest request) {
		Task task = new Task();
		
		task.setTaskTitle(request.getTaskTitle());
		task.setDescription(request.getDescription());
        task.setDueDate(request.getDueDate());
        task.setPriority(Priority.valueOf(request.getPriority()));
        task.setStatus(TaskStatus.valueOf(request.getStatus()));

        return task;
	}
	
	public static TaskResponse toResponse(Task task) {
		
		TaskResponse response = new TaskResponse();
		
		 response.setTaskId(task.getTaskId());
		 response.setTaskTitle(task.getTaskTitle());
		 response.setDescription(task.getDescription());
		 response.setCreatedAt(task.getCreatedAt());
		 response.setDueDate(task.getDueDate());
		 response.setPriority(task.getPriority().name());
		 response.setStatus(task.getStatus().name());
		 
		 return response;
	}
}
