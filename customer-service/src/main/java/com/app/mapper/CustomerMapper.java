package com.app.mapper;

import com.app.dto.CustomerDTO;
import com.app.entity.Customer;

public class CustomerMapper{


public static CustomerDTO toDTO(Customer customer) {
    CustomerDTO dto = new CustomerDTO();
    dto.setId(customer.getId());
    dto.setFullName(customer.getFirstName() + " " + customer.getLastName());
    dto.setAge(customer.getAge());
    dto.setGender(customer.getGender());
    dto.setCity(customer.getCity());
    dto.setMobile(customer.getMobile()); // ✅ No conversion needed
    dto.setEmail(customer.getEmail());
    return dto;
}

public static Customer toEntity(CustomerDTO dto) {
    Customer customer = new Customer();
    String[] names = dto.getFullName().trim().split("\\s+", 2);
    customer.setFirstName(names[0]);
    customer.setLastName(names.length > 1 ? names[1] : "");
    customer.setAge(dto.getAge());
    customer.setGender(dto.getGender());
    customer.setCity(dto.getCity());
    customer.setMobile(dto.getMobile()); // ✅ No conversion needed
    customer.setEmail(dto.getEmail());
    return customer;
}
}
