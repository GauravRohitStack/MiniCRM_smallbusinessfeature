package com.jbm.minicrm.app.controller;

import org.springframework.web.bind.annotation.*;

import com.jbm.minicrm.app.model.Lead;
import com.jbm.minicrm.app.service.LeadService;

import java.util.List;

@RestController
@RequestMapping("/api/leads")
public class LeadController {

    private final LeadService leadService;

    public LeadController(LeadService leadService) {
        this.leadService = leadService;
    }

    @PostMapping("/create")
    public Lead createLead(@RequestParam Long customerId,
                           @RequestParam Long userId,
                           @RequestBody Lead lead) {
        return leadService.createLead(customerId, userId, lead);
    }

    @GetMapping
    public List<Lead> getAllLeads() {
        return leadService.getAllLeads();
    }

    @PutMapping("/{id}/status")
    public Lead updateStatus(@PathVariable Long id,
                             @RequestParam Lead.LeadStatus status) {
        return leadService.updateStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public String deleteLead(@PathVariable Long id) {
        leadService.deleteLead(id);
        return "Lead deleted successfully";
    }
}