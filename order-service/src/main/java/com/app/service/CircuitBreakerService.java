package com.app.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.app.client.CustomerClient;
import com.app.client.ProductClient;
import com.app.model.CustomerDTO;
import com.app.model.ProductDTO;
import com.app.model.ResponseCustomer;
import com.app.model.ResponseProduct;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class CircuitBreakerService {

    private final CustomerClient customerClient;
    private final ProductClient productClient;

    public CircuitBreakerService(CustomerClient customerClient, ProductClient productClient) {
        this.customerClient = customerClient;
        this.productClient = productClient;
    }

    // === Customer ===

 // Customer
    @CircuitBreaker(name = "customerServiceCB", fallbackMethod = "fallbackCustomer")
    public ResponseCustomer getCustomerById(Long id) {
        CustomerDTO dto = customerClient.getCustomerById(id);
        return new ResponseCustomer(dto, false, null);  // ✅ Wrap it
    }

    public ResponseCustomer fallbackCustomer(Long id, Throwable ex) {
        CustomerDTO fallback = CustomerDTO.builder()
            .id(id)
            .fullName("Unavailable")
            .age(0)
            .email("N/A")
            .mobile("N/A")
            .gender("N/A")
            .build();

        return new ResponseCustomer(fallback, true, ex.getMessage());
    }

    // Product
    @CircuitBreaker(name = "productServiceCB", fallbackMethod = "fallbackProduct")
    public ResponseProduct getProductById(Long id) {
        ProductDTO dto = productClient.getProductById(id);
        return new ResponseProduct(dto, false, null);  // ✅ Wrap it
    }

    public ResponseProduct fallbackProduct(Long id, Throwable ex) {
        ProductDTO fallback = ProductDTO.builder()
            .id(id)
            .name("Unavailable")
            .price(BigDecimal.ZERO)
            .build();

        return new ResponseProduct(fallback, true, ex.getMessage());
    }

}

