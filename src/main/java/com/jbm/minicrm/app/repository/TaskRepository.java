package com.jbm.minicrm.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jbm.minicrm.app.model.Task;
import com.jbm.minicrm.app.model.Task.TaskStatus;

public interface TaskRepository extends JpaRepository<Task, Long> {
	long countByStatus(String status);

	long countByStatus(TaskStatus completed);
}