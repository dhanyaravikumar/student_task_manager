package com.studenttaskmanager.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.studenttaskmanager.enums.Priority;
import com.studenttaskmanager.enums.TaskStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tasks")
public class Task {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long taskId;
	
	@NotBlank(message = "Task Title is required")
	@Size(max = 150, message = "Task title cannot exceed 150 characters")
	@Column(name = "task_title", nullable = false, length = 150)
	private String taskTitle;
	
	@Column(name = "description", columnDefinition = "TEXT")
	private String description;
	
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	
	@NotNull(message = "Due Date is required")
	@Column(name = "due_date", nullable = false)
	private LocalDate dueDate;
	
	@NotBlank(message = "Priority is required")
	@Pattern(regexp = "HIGH|MEDIUM|LOW", message = "Priority must be HIGH, MEDIUM, LOW")
	@Column(name = "priority", nullable = false, length = 10)
	@Enumerated(EnumType.STRING)
	private Priority priority;
	
	@NotBlank(message = "Status is required")
	@Pattern(regexp = "PENDING|IN_PROGRESS|COMPLETED", message = "Status must be PENDING, IN_PROGRESS, COMPLETED")
	@Column(name = "status", nullable = false, length = 20)
	@Enumerated(EnumType.STRING)
	private TaskStatus status;

	public Long getTaskId() {
		return taskId;
	}

	public String getTaskTitle() {
		return taskTitle;
	}

	public void setTaskTitle(String taskTitle) {
		this.taskTitle = taskTitle;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}

	public Priority getPriority() {
		return priority;
	}

	public void setPriority(Priority priority) {
		this.priority = priority;
	}

	public TaskStatus getStatus() {
		return status;
	}

	public void setStatus(TaskStatus status) {
		this.status = status;
	}
	
	@PrePersist
	public void onCreate() {
	    createdAt = LocalDateTime.now();
	}
}
