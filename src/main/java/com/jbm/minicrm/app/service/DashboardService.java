package com.jbm.minicrm.app.service;

import org.springframework.stereotype.Service;

import com.jbm.minicrm.app.dto.DashboardResponseDTO;
import com.jbm.minicrm.app.model.Lead.LeadStatus;
import com.jbm.minicrm.app.repository.CustomerRepository;
import com.jbm.minicrm.app.repository.LeadRepository;
import com.jbm.minicrm.app.repository.TaskRepository;

@Service
public class DashboardService {

    private final CustomerRepository customerRepository;
    private final LeadRepository leadRepository;
    private final TaskRepository taskRepository;

    public DashboardService(CustomerRepository customerRepository,
                            LeadRepository leadRepository,
                            TaskRepository taskRepository) {
        this.customerRepository = customerRepository;
        this.leadRepository = leadRepository;
        this.taskRepository = taskRepository;
    }

//    public DashboardResponseDTO getDashboardStats() {
//
//        long totalCustomers = customerRepository.count();
//        long totalLeads = leadRepository.count();
//        long openLeads = leadRepository.countByStatus(LeadStatus.OPEN);
//        long convertedLeads = leadRepository.countByStatus("CONVERTED");
//        long totalTasks = taskRepository.count();
//        long completedTasks = taskRepository.countByStatus("COMPLETED");
//
//        return new DashboardResponseDTO(
//                totalCustomers,
//                totalLeads,
//                openLeads,
//                convertedLeads,
//                totalTasks,
//                completedTasks
//        );
//    }
    
    
    
    public DashboardResponseDTO getDashboardStats() {

        long totalCustomers = customerRepository.count();
        long totalLeads = leadRepository.count();

        long openLeads = leadRepository.countByStatus(LeadStatus.OPEN);
        long convertedLeads = leadRepository.countByStatus(LeadStatus.CONVERTED);

        long totalTasks = taskRepository.count();
        long completedTasks = taskRepository.countByStatus(
                com.jbm.minicrm.app.model.Task.TaskStatus.COMPLETED
        );

        return new DashboardResponseDTO(
                totalCustomers,
                totalLeads,
                openLeads,
                convertedLeads,
                totalTasks,
                completedTasks
        );
    }
    
    
     
}