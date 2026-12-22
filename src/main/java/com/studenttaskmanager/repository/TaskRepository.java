package com.studenttaskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studenttaskmanager.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long>{

}
