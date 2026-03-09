////package com.jbm.minicrm.app.service;
////
////import org.springframework.stereotype.Service;
////
////import com.jbm.minicrm.app.dto.CustomerRequestDTO;
////import com.jbm.minicrm.app.dto.CustomerResponseDTO;
////import com.jbm.minicrm.app.exception.ResourceNotFoundException;
////import com.jbm.minicrm.app.model.Customer;
////import com.jbm.minicrm.app.repository.CustomerRepository;
////
////import org.springframework.data.domain.Page;
////import org.springframework.data.domain.Pageable;
////
////@Service
////public class CustomerService {
////
////    private final CustomerRepository customerRepository;
////
////    public CustomerService(CustomerRepository customerRepository) {
////        this.customerRepository = customerRepository;
////    }
////
////    // ✅ CREATE
////    public CustomerResponseDTO createCustomer(CustomerRequestDTO request) {
////
////        Customer customer = new Customer();
////        customer.setName(request.getName());
////        customer.setEmail(request.getEmail());
////        customer.setPhone(request.getPhone());
////
////        Customer saved = customerRepository.save(customer);
////
////        return mapToDTO(saved);
////    }
////
////    // ✅ GET ALL WITH PAGINATION + SEARCH
////    public Page<CustomerResponseDTO> getAllCustomers(String search, Pageable pageable) {
////
////        Page<Customer> customers;
////
////        if (search != null && !search.isEmpty()) {
////            customers = customerRepository
////                    .findByNameContainingIgnoreCase(search, pageable);
////        } else {
//////            customers = customerRepository.findAll(pageable);
////        	customers = customerRepository.findByDeletedFalse(pageable);
////        }
////
////        return customers.map(this::mapToDTO);
////    }
////
////    // ✅ GET BY ID
////    public CustomerResponseDTO getCustomerById(Long id) {
////
////        Customer customer = customerRepository.findById(id)
////                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
////
////        return mapToDTO(customer);
////    }
////
////    // ✅ UPDATE
////    public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO request) {
////
////        Customer existing = customerRepository.findById(id)
////                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
////
////        existing.setName(request.getName());
////        existing.setEmail(request.getEmail());
////        existing.setPhone(request.getPhone());
////
////        Customer updated = customerRepository.save(existing);
////
////        return mapToDTO(updated);
////    }
////
////    // ✅ DELETE
////    public void deleteCustomer(Long id) {
////
////        Customer existing = customerRepository.findById(id)
////                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
////
////        customerRepository.delete(existing);
////    }
////
////    // ✅ PRIVATE MAPPER METHOD (Clean Architecture)
////    private CustomerResponseDTO mapToDTO(Customer customer) {
////        return new CustomerResponseDTO(
////                customer.getId(),
////                customer.getName(),
////                customer.getEmail(),
////                customer.getPhone(),
////                customer.getCreatedAt(),
////                customer.getUpdatedAt()
////        );
////    }
////}
//
//
//
//package com.jbm.minicrm.app.service;
//
//import org.springframework.stereotype.Service;
//
//import com.jbm.minicrm.app.dto.CustomerRequestDTO;
//import com.jbm.minicrm.app.dto.CustomerResponseDTO;
//import com.jbm.minicrm.app.exception.ResourceNotFoundException;
//import com.jbm.minicrm.app.model.Customer;
//import com.jbm.minicrm.app.repository.CustomerRepository;
//
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//
//@Service
//public class CustomerService {
//
//    private final CustomerRepository customerRepository;
//
//    public CustomerService(CustomerRepository customerRepository) {
//        this.customerRepository = customerRepository;
//    }
//
//    // ✅ CREATE
//    public CustomerResponseDTO createCustomer(CustomerRequestDTO request) {
//
//        Customer customer = new Customer();
//        customer.setName(request.getName());
//        customer.setEmail(request.getEmail());
//        customer.setPhone(request.getPhone());
//
//        Customer saved = customerRepository.save(customer);
//
//        return mapToDTO(saved);
//    }
//
//    // ✅ GET ALL WITH PAGINATION + SEARCH (Exclude Deleted)
////    public Page<CustomerResponseDTO> getAllCustomers(String search, Pageable pageable) {
////
////        Page<Customer> customers;
////
////        if (search != null && !search.isEmpty()) {
////            customers = customerRepository
////                    .findByNameContainingIgnoreCaseAndDeletedFalse(search, pageable);
////        } else {
////            customers = customerRepository.findByDeletedFalse(pageable);
////        }
////
////        return customers.map(this::mapToDTO);
////    }
//    
//    
//    public Page<CustomerResponseDTO> getAllCustomers(String search, Pageable pageable) {
//
//        Page<Customer> customers;
//
//        if (search != null && !search.isEmpty()) {
//            customers = customerRepository
//                    .findByNameContainingIgnoreCaseAndDeletedFalse(search, pageable);
//            
//            
//            
//            
//            
//        } else {
//            customers = customerRepository
//                    .findByDeletedFalse(pageable);
//        }
//
//        return customers.map(this::mapToDTO);
//    }
//    
//    
//    
//
//    // ✅ GET BY ID (Exclude Deleted)
//    public CustomerResponseDTO getCustomerById(Long id) {
//
//        Customer customer = customerRepository
//                .findByIdAndDeletedFalse(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
//
//        return mapToDTO(customer);
//    }
//
//    // ✅ UPDATE (Exclude Deleted)
//    public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO request) {
//
//        Customer existing = customerRepository
//                .findByIdAndDeletedFalse(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
//
//        existing.setName(request.getName());
//        existing.setEmail(request.getEmail());
//        existing.setPhone(request.getPhone());
//
//        Customer updated = customerRepository.save(existing);
//
//        return mapToDTO(updated);
//    }
//
//    // ✅ SOFT DELETE
//    public void deleteCustomer(Long id) {
//
//        Customer existing = customerRepository
//                .findByIdAndDeletedFalse(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
//
//        existing.setDeleted(true);
//        customerRepository.save(existing);
//    }
//
//    // ✅ PRIVATE MAPPER METHOD
//    private CustomerResponseDTO mapToDTO(Customer customer) {
//        return new CustomerResponseDTO(
//                customer.getId(),
//                customer.getName(),
//                customer.getEmail(),
//                customer.getPhone(),
//                customer.getCreatedAt(),
//                customer.getUpdatedAt()
//        );
//    }
//}
//




package com.jbm.minicrm.app.service;

import java.io.File;
import java.io.IOException;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.jbm.minicrm.app.dto.CustomerRequestDTO;
import com.jbm.minicrm.app.dto.CustomerResponseDTO;
import com.jbm.minicrm.app.exception.ResourceNotFoundException;
import com.jbm.minicrm.app.model.Customer;
import com.jbm.minicrm.app.repository.CustomerRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final String uploadDir = "uploads/";
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // ✅ CREATE WITH IMAGE
//    public CustomerResponseDTO createCustomer(
//            String name,
//            String email,
//            String phone,
//            MultipartFile file
//    ) throws IOException {
//
//        Customer customer = new Customer();
//        customer.setName(name);
//        customer.setEmail(email);
//        customer.setPhone(phone);
//
//        // 🔥 IMAGE LOGIC
//        if (file != null && !file.isEmpty()) {
//
//            File directory = new File(uploadDir);
//            if (!directory.exists()) {
//                directory.mkdirs();
//            }
//
//            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
//            file.transferTo(new File(uploadDir + fileName));
//
//            customer.setProfileImage(fileName);
//        }
//
//        Customer saved = customerRepository.save(customer);
//
//        return mapToDTO(saved);
//    }
    
    
    public CustomerResponseDTO createCustomer(
            CustomerRequestDTO request,
            MultipartFile image
    ) {

        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());

        // ✅ Handle image (store in DB as byte[])
        try {
            if (image != null && !image.isEmpty()) {
                customer.setProfileImage(image.getBytes());
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to upload image");
        }

        Customer saved = customerRepository.save(customer);

        return mapToDTO(saved);
    }
    
    
    
    
    

    // ✅ GET ALL (Exclude Deleted)
    public Page<CustomerResponseDTO> getAllCustomers(String search, Pageable pageable) {

        Page<Customer> customers;

        if (search != null && !search.trim().isEmpty()) {
            customers = customerRepository
                    .findByNameContainingIgnoreCaseAndDeletedFalse(search, pageable);
        } else {
            customers = customerRepository
                    .findByDeletedFalse(pageable);
        }

        return customers.map(this::mapToDTO);
    }

    // ✅ GET BY ID
    public CustomerResponseDTO getCustomerById(Long id) {

        Customer customer = customerRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        return mapToDTO(customer);
    }

    // ✅ UPDATE WITH IMAGE
    
//    public CustomerResponseDTO updateCustomer(
//            Long id,
//            String name,
//            String email,
//            String phone,
//            MultipartFile file
//    ) throws IOException {
//
//        Customer existing = customerRepository
//                .findByIdAndDeletedFalse(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
//
//        existing.setName(name);
//        existing.setEmail(email);
//        existing.setPhone(phone);
//
//        if (file != null && !file.isEmpty()) {
//
//            File directory = new File(uploadDir);
//            if (!directory.exists()) {
//                directory.mkdirs();
//            }
//
//            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
//            file.transferTo(new File(uploadDir + fileName));
//
//            existing.setProfileImage(fileName);
//        }
//
//        Customer updated = customerRepository.save(existing);
//
//        return mapToDTO(updated);
//    }

    public CustomerResponseDTO updateCustomer(
            Long id,
            CustomerRequestDTO request,
            MultipartFile image
    ) {

        Customer existing = customerRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        existing.setName(request.getName());
        existing.setEmail(request.getEmail());
        existing.setPhone(request.getPhone());

        try {
            if (image != null && !image.isEmpty()) {
                existing.setProfileImage(image.getBytes());
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to upload image");
        }

        Customer updated = customerRepository.save(existing);

        return mapToDTO(updated);
    }
    
    
    
    
    // ✅ SOFT DELETE
    public void deleteCustomer(Long id) {

        Customer existing = customerRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        existing.setDeleted(true);
        customerRepository.save(existing);
    }

    // ✅ PRIVATE MAPPER
    private CustomerResponseDTO mapToDTO(Customer customer) {
        return new CustomerResponseDTO(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getCreatedAt(),
                customer.getUpdatedAt()
        );
    }
}






