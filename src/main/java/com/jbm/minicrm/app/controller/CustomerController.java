////package com.jbm.minicrm.app.controller;
////
////import org.springframework.web.bind.annotation.*;
////
////import com.jbm.minicrm.app.model.Customer;
////import com.jbm.minicrm.app.service.CustomerService;
////
////import org.springframework.data.domain.Page;
////import org.springframework.data.domain.Pageable;
////import org.springframework.data.web.PageableDefault;
////
////import java.util.List;
////
////@RestController
////@RequestMapping("/api/customers")
////public class CustomerController {
////
////    private final CustomerService customerService;
////
////    public CustomerController(CustomerService customerService) {
////        this.customerService = customerService;
////    }
////
////    @PostMapping
////    public Customer createCustomer(@RequestBody Customer customer) {
////        return customerService.createCustomer(customer);
////    }
////
//////    @GetMapping
//////    public List<Customer> getAllCustomers() {
//////        return customerService.getAllCustomers();
//////    }
////
////    @GetMapping("/{id}")
////    public Customer getCustomerById(@PathVariable Long id) {
////        return customerService.getCustomerById(id);
////    }
////
////    @PutMapping("/{id}")
////    public Customer updateCustomer(@PathVariable Long id,
////                                   @RequestBody Customer customer) {
////        return customerService.updateCustomer(id, customer);
////    }
////
////    @DeleteMapping("/{id}")
////    public String deleteCustomer(@PathVariable Long id) {
////        customerService.deleteCustomer(id);
////        return "Customer deleted successfully";
////    }
////    
////    
////    @GetMapping
////    public Page<Customer> getAllCustomers(
////            @RequestParam(required = false) String search,
////            @PageableDefault(size = 5) Pageable pageable
////    ) {
////        return customerService.getAllCustomers(search, pageable);
////    }
////    
////   
////}
//
//
//
//
//
//package com.jbm.minicrm.app.controller;
//
//import org.springframework.web.bind.annotation.*;
//
//import com.jbm.minicrm.app.dto.ApiResponse;
//import com.jbm.minicrm.app.dto.CustomerRequestDTO;
//import com.jbm.minicrm.app.dto.CustomerResponseDTO;
//import com.jbm.minicrm.app.service.CustomerService;
//
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.web.PageableDefault;
//
//@RestController
//@RequestMapping("/api/customers")
//public class CustomerController {
//
//    private final CustomerService customerService;
//
//    public CustomerController(CustomerService customerService) {
//        this.customerService = customerService;
//    }
//
//    // ✅ CREATE
//    @PostMapping
//    public CustomerResponseDTO createCustomer(
//            @RequestBody CustomerRequestDTO request
//    ) {
//        return customerService.createCustomer(request);
//    }
//
//    // ✅ GET ALL (Pagination + Search)
////    @GetMapping
////    public Page<CustomerResponseDTO> getAllCustomers(
////            @RequestParam(required = false) String search,
////            @PageableDefault(size = 5) Pageable pageable
////    ) {
////        return customerService.getAllCustomers(search, pageable);
////    }
//
//    @GetMapping
//    public ApiResponse<Page<CustomerResponseDTO>> getAllCustomers(
//            @RequestParam(required = false) String search,
//            @PageableDefault(size = 5) Pageable pageable
//    ) {
//
//        Page<CustomerResponseDTO> customers =
//                customerService.getAllCustomers(search, pageable);
//
//        return new ApiResponse<>(
//                true,
//                "Customers fetched successfully",
//                customers
//        );
//    }
//    
//    
//    
//    
//    
//    
//    // ✅ GET BY ID
////    @GetMapping("/{id}")
////    public CustomerResponseDTO getCustomerById(
////            @PathVariable Long id
////    ) {
////        return customerService.getCustomerById(id);
////    }
//    
//    
//    @GetMapping("/{id}")
//    public ApiResponse<CustomerResponseDTO> getCustomerById(@PathVariable Long id) {
//
//        CustomerResponseDTO customer = customerService.getCustomerById(id);
//
//        return new ApiResponse<>(
//                true,
//                "Customer fetched successfully",
//                customer
//        );
//    }
//    
//    
//
//    // ✅ UPDATE
//    @PutMapping("/{id}")
//    public CustomerResponseDTO updateCustomer(
//            @PathVariable Long id,
//            @RequestBody CustomerRequestDTO request
//    ) {
//        return customerService.updateCustomer(id, request);
//    }
//
//    // ✅ DELETE
////    @DeleteMapping("/{id}")
////    public String deleteCustomer(@PathVariable Long id) {
////        customerService.deleteCustomer(id);
////        return "Customer deleted successfully";
////    }
////}
//
//    @DeleteMapping("/{id}")
//    public ApiResponse<String> deleteCustomer(@PathVariable Long id) {
//
//        customerService.deleteCustomer(id);
//
//        return new ApiResponse<>(
//                true,
//                "Customer deleted successfully",
//                null
//        );
//    }
//}
//
//
//

package com.jbm.minicrm.app.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.jbm.minicrm.app.dto.ApiResponse;
import com.jbm.minicrm.app.dto.CustomerRequestDTO;
import com.jbm.minicrm.app.dto.CustomerResponseDTO;
import com.jbm.minicrm.app.service.CustomerService;

import java.io.IOException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // =========================
    // ✅ CREATE CUSTOMER WITH IMAGE
    // =========================
//    @PostMapping(consumes = "multipart/form-data")
//    public ApiResponse<CustomerResponseDTO> createCustomer(
//            @RequestParam String name,
//            @RequestParam String email,
//            @RequestParam String phone,
//            @RequestParam(required = false) MultipartFile image
//    ) {
//
//        CustomerResponseDTO saved;
//		try {
//			saved = customerService.createCustomer(name, email, phone, image);
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//
//        return new ApiResponse<>(
//                true,
//                "Customer created successfully",
//                saved
//        );
//    }
    
    
//    
//    @PostMapping(consumes = "multipart/form-data")
//    public ApiResponse<CustomerResponseDTO> createCustomer(
//            @RequestPart("data") CustomerRequestDTO request,
//            @RequestPart(value = "image", required = false) MultipartFile image
//    ) {
//
//        CustomerResponseDTO saved =
//                customerService.createCustomer(request, image);
//
//        return new ApiResponse<>(true, "Customer created successfully", saved);
//    }
//    
    
    
    
    @PostMapping(consumes = "multipart/form-data")
    public ApiResponse<CustomerResponseDTO> createCustomer(
            @RequestPart("data") CustomerRequestDTO request,
            @RequestPart(value = "image", required = false) MultipartFile image
    ) {
        CustomerResponseDTO saved =
                customerService.createCustomer(request, image);

        return new ApiResponse<>(true, "Customer created successfully", saved);
    }
    
    
    

    // =========================
    // ✅ GET ALL (Pagination + Search)
    // =========================
    @GetMapping
    public ApiResponse<Page<CustomerResponseDTO>> getAllCustomers(
            @RequestParam(required = false) String search,
            @PageableDefault(size = 5) Pageable pageable
    ) {

        Page<CustomerResponseDTO> customers =
                customerService.getAllCustomers(search, pageable);

        return new ApiResponse<>(
                true,
                "Customers fetched successfully",
                customers
        );
    }

    // =========================
    // ✅ GET BY ID
    // =========================
    @GetMapping("/{id}")
    public ApiResponse<CustomerResponseDTO> getCustomerById(
            @PathVariable Long id
    ) {

        CustomerResponseDTO customer =
                customerService.getCustomerById(id);

        return new ApiResponse<>(
                true,
                "Customer fetched successfully",
                customer
        );
    } 

    // =========================
    // ✅ UPDATE (WITH OPTIONAL IMAGE)
    // =========================
//    @PutMapping(value = "/{id}", consumes = "multipart/form-data")
//    public ApiResponse<CustomerResponseDTO> updateCustomer(
//            @PathVariable Long id,
//            @RequestParam String name,
//            @RequestParam String email,
//            @RequestParam String phone,
//            @RequestParam(required = false) MultipartFile image
//    ) {
//
//        CustomerResponseDTO updated;
//		try {
//			updated = customerService.updateCustomer(id, name, email, phone, image);
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//
//        return new ApiResponse<>(
//                true,
//                "Customer updated successfully",
//                updated
//        );
//    }
    
    
    
    
    @PutMapping(value = "/{id}", consumes = "multipart/form-data")
    public ApiResponse<CustomerResponseDTO> updateCustomer(
            @PathVariable Long id,
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam(required = false) MultipartFile image
    ) {

        CustomerRequestDTO request = new CustomerRequestDTO();
        request.setName(name);
        request.setEmail(email);
        request.setPhone(phone);

        CustomerResponseDTO updated =
                customerService.updateCustomer(id, request, image);

        return new ApiResponse<>(
                true,
                "Customer updated successfully",
                updated
        );
    }
    
    
    
   

    // =========================
    // ✅ SOFT DELETE
    // =========================
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteCustomer(@PathVariable Long id) {

        customerService.deleteCustomer(id);

        return new ApiResponse<>(
                true,
                "Customer deleted successfully",
                null
        );
    }
}








