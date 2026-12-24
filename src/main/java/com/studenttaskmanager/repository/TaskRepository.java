package com.studenttaskmanager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studenttaskmanager.entity.Task;
import com.studenttaskmanager.enums.Priority;
import com.studenttaskmanager.enums.TaskStatus;

public interface TaskRepository extends JpaRepository<Task, Long>{
	List<Task> findByStatus(TaskStatus status);
	List<Task> findByPriority(Priority priority);
}
