package com.app.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.app.dto.CustomerDTO;
import com.app.entity.Customer;
import com.app.exception.CustomerNotFoundException;
import com.app.exception.EmailAlreadyExistsException;
import com.app.mapper.CustomerMapper;
import com.app.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerDTO create(Customer customer) {
    	
    	 if (customerRepository.existsByEmail(customer.getEmail())) {
    	        throw new EmailAlreadyExistsException("Email already exists!");
    	    }
    	
        Customer savedCustomer = customerRepository.save(customer);
        return CustomerMapper.toDTO(savedCustomer);
    }

    @Override
    public List<CustomerDTO> getAllCustomers() {
        List<Customer> customers = customerRepository.findAll();
        return customers.stream()
                .map(CustomerMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CustomerDTO getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with ID: " + id));
        return CustomerMapper.toDTO(customer);
    }

    @Override
    public CustomerDTO update(Customer customer, Long id) {
        Customer existing = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with ID: " + id));

        existing.setFirstName(customer.getFirstName());
        existing.setLastName(customer.getLastName());
        existing.setAge(customer.getAge());
        existing.setGender(customer.getGender());
        existing.setCity(customer.getCity());
        existing.setMobile(customer.getMobile());
        existing.setEmail(customer.getEmail());

        Customer updated = customerRepository.save(existing);
        return CustomerMapper.toDTO(updated);
    }

    @Override
    public void deleteCustomerById(Long id) {
    	 Customer existing = customerRepository.findById(id)
                 .orElseThrow(() -> new CustomerNotFoundException("Customer not found with ID: " + id));

    	 customerRepository.delete(existing);
    }

    @Override
    public void deleteAllCustomers() {
        customerRepository.deleteAll();
    }
}
