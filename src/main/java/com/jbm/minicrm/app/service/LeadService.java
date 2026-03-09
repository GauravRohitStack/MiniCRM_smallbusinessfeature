package com.jbm.minicrm.app.service;

import org.springframework.stereotype.Service;

import com.jbm.minicrm.app.model.Customer;
import com.jbm.minicrm.app.model.Lead;
import com.jbm.minicrm.app.model.User;
import com.jbm.minicrm.app.repository.CustomerRepository;
import com.jbm.minicrm.app.repository.LeadRepository;
import com.jbm.minicrm.app.repository.UserRepository;

import java.util.List;

@Service
public class LeadService {

    private final LeadRepository leadRepository;
    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;

    public LeadService(LeadRepository leadRepository,
                       CustomerRepository customerRepository,
                       UserRepository userRepository) {
        this.leadRepository = leadRepository;
        this.customerRepository = customerRepository;
        this.userRepository = userRepository;
    }

    public Lead createLead(Long customerId, Long userId, Lead lead) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        lead.setCustomer(customer);
        lead.setAssignedTo(user);

        return leadRepository.save(lead);
    }

    public List<Lead> getAllLeads() {
        return leadRepository.findAll();
    }

    public Lead updateStatus(Long id, Lead.LeadStatus status) {
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lead not found"));

        lead.setStatus(status);
        return leadRepository.save(lead);
    }

    public void deleteLead(Long id) {
        leadRepository.deleteById(id);
    }
}