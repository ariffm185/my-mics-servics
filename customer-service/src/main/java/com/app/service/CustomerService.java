package com.app.service;

import java.util.List;

import com.app.dto.CustomerDTO;
import com.app.entity.Customer;

public interface CustomerService {

	CustomerDTO create(Customer customer);
	List<CustomerDTO> getAllCustomers();
	CustomerDTO getCustomerById(Long id);
	CustomerDTO update(Customer customer,Long id);
	void deleteCustomerById(Long id);
	void deleteAllCustomers();
}
