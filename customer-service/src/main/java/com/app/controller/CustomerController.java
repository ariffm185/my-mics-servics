package com.app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.CustomerDTO;
import com.app.entity.Customer;
import com.app.service.CustomerServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
@Validated
public class CustomerController {

    private final CustomerServiceImpl customerServiceImpl;

    public CustomerController(CustomerServiceImpl customerServiceImpl) {
		super();
		this.customerServiceImpl = customerServiceImpl;
	}

	// Create a new customer
    @PostMapping("/create")
    public ResponseEntity<CustomerDTO> createCustomer(@Valid @RequestBody Customer customer) {
        CustomerDTO created = customerServiceImpl.create(customer);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // Get all customers
    @GetMapping("/all")
    public ResponseEntity<List<CustomerDTO>> getAllCustomers() {
        List<CustomerDTO> list = customerServiceImpl.getAllCustomers();
        return ResponseEntity.ok(list);
    }

    // Get customer by ID
    @GetMapping("/{id}")
    public ResponseEntity<CustomerDTO> getCustomerById(@PathVariable Long id) {
        CustomerDTO dto = customerServiceImpl.getCustomerById(id);
        return ResponseEntity.ok(dto);
    }

    // Update customer by ID
    @PutMapping("/{id}")
    public ResponseEntity<CustomerDTO> updateCustomer(@Valid @RequestBody Customer customer, @PathVariable Long id) {
        CustomerDTO updated = customerServiceImpl.update(customer, id);
        return ResponseEntity.ok(updated);
    }

    // Delete customer by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCustomerById(@PathVariable Long id) {
    	customerServiceImpl.deleteCustomerById(id);
        return ResponseEntity.ok("Customer deleted successfully."); // HTTP 200
    }

    // Delete all customers
    @DeleteMapping
    public ResponseEntity<String> deleteAllCustomers() {
    	customerServiceImpl.deleteAllCustomers();
        return ResponseEntity.ok("deleted All Customers!"); // HTTP 200

    }
}
