package com.jbm.minicrm.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jbm.minicrm.app.model.Customer;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

//Page<Customer> findByNameContainingIgnoreCase(String name, Pageable pageable);
long count();

Page<Customer> findByDeletedFalse(Pageable pageable);

Page<Customer> findByNameContainingIgnoreCaseAndDeletedFalse(String name, Pageable pageable);

Optional<Customer> findByIdAndDeletedFalse(Long id);

}