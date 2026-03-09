package com.jbm.minicrm.app.service;

import org.springframework.stereotype.Service;

import com.jbm.minicrm.app.model.Lead;
import com.jbm.minicrm.app.model.Task;
import com.jbm.minicrm.app.repository.LeadRepository;
import com.jbm.minicrm.app.repository.TaskRepository;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final LeadRepository leadRepository;

    public TaskService(TaskRepository taskRepository,
                       LeadRepository leadRepository) {
        this.taskRepository = taskRepository;
        this.leadRepository = leadRepository;
    }

    public Task createTask(Long leadId, Task task) {

        Lead lead = leadRepository.findById(leadId)
                .orElseThrow(() -> new RuntimeException("Lead not found"));

        task.setLead(lead);

        return taskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task updateStatus(Long id, Task.TaskStatus status) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setStatus(status);
        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}