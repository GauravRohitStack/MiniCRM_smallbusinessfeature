package com.jbm.minicrm.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jbm.minicrm.app.model.Lead;
import com.jbm.minicrm.app.model.Lead.LeadStatus;

public interface LeadRepository extends JpaRepository<Lead, Long> {
	long countByStatus(LeadStatus status);
}