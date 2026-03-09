package com.jbm.minicrm.app.dto;

public class DashboardResponseDTO {

    private long totalCustomers;
    private long totalLeads;
    private long openLeads;
    private long convertedLeads;
    private long totalTasks;
    private long completedTasks;

    public DashboardResponseDTO() {
    }

    public DashboardResponseDTO(long totalCustomers,
                                long totalLeads,
                                long openLeads,
                                long convertedLeads,
                                long totalTasks,
                                long completedTasks) {
        this.totalCustomers = totalCustomers;
        this.totalLeads = totalLeads;
        this.openLeads = openLeads;
        this.convertedLeads = convertedLeads;
        this.totalTasks = totalTasks;
        this.completedTasks = completedTasks;
    }

    // Getters & Setters

    public long getTotalCustomers() { return totalCustomers; }
    public void setTotalCustomers(long totalCustomers) { this.totalCustomers = totalCustomers; }

    public long getTotalLeads() { return totalLeads; }
    public void setTotalLeads(long totalLeads) { this.totalLeads = totalLeads; }

    public long getOpenLeads() { return openLeads; }
    public void setOpenLeads(long openLeads) { this.openLeads = openLeads; }

    public long getConvertedLeads() { return convertedLeads; }
    public void setConvertedLeads(long convertedLeads) { this.convertedLeads = convertedLeads; }

    public long getTotalTasks() { return totalTasks; }
    public void setTotalTasks(long totalTasks) { this.totalTasks = totalTasks; }

    public long getCompletedTasks() { return completedTasks; }
    public void setCompletedTasks(long completedTasks) { this.completedTasks = completedTasks; }
}