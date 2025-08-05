package com.app.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.app.dto.OrderDTO;
import com.app.entity.Order;
import com.app.exception.CustomerNotFoundException;
import com.app.exception.OrderNotFoundException;
import com.app.exception.ProductNotFoundException;
import com.app.mapper.OrderMapper;
import com.app.model.CustomerDTO;
import com.app.model.ProductDTO;
import com.app.model.ResponseCustomer;
import com.app.model.ResponseProduct;
import com.app.repository.OrderRepository;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CircuitBreakerService circuitBreakerService;

    public OrderServiceImpl(OrderRepository orderRepository, CircuitBreakerService circuitBreakerService) {
        this.orderRepository = orderRepository;
        this.circuitBreakerService = circuitBreakerService;
    }

    @Override
    public OrderDTO placeOrder(Order order) {
        ResponseCustomer responseCustomer = circuitBreakerService.getCustomerById(order.getCustomerId());
        ResponseProduct responseProduct = circuitBreakerService.getProductById(order.getProductId());

        // === Null / Fallback Validation ===
        if (responseCustomer.getCustomerDTO() == null || responseCustomer.isError()) {
            throw new CustomerNotFoundException("Unable to fetch customer with ID: " + order.getCustomerId()
                    + ". Reason: " + responseCustomer.getErrorMsg());
        }

        if (responseProduct.getProductDTO() == null || responseProduct.isError()) {
            throw new ProductNotFoundException("Unable to fetch product with ID: " + order.getProductId()
                    + ". Reason: " + responseProduct.getErrorMsg());
        }

        // === Calculate totalPrice separately ===
        BigDecimal price = responseProduct.getProductDTO().getPrice();
        BigDecimal totalPrice = price.multiply(BigDecimal.valueOf(order.getQuantity()));

        // === Save order entity ===
        Order saved = orderRepository.save(order);

        // === Return DTO with calculated totalPrice ===
        return OrderMapper.toDTO(
                saved,
                responseCustomer.getCustomerDTO(),
                responseProduct.getProductDTO(),
                totalPrice
        );
    }

    @Override
    public List<OrderDTO> getAllOrders() {
        return orderRepository.findAll().stream()
            .map(order -> {
                ResponseCustomer customerResponse = circuitBreakerService.getCustomerById(order.getCustomerId());
                ResponseProduct productResponse = circuitBreakerService.getProductById(order.getProductId());

                CustomerDTO customerDTO = customerResponse.getCustomerDTO();
                ProductDTO productDTO = productResponse.getProductDTO();

                // === Calculate totalPrice again for each order ===
                BigDecimal totalPrice = productDTO.getPrice().multiply(BigDecimal.valueOf(order.getQuantity()));

                return OrderMapper.toDTO(order, customerDTO, productDTO, totalPrice);
            })
            .toList();
    }
    
    @Override
    public OrderDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with ID: " + id));

        ResponseCustomer customerResponse = circuitBreakerService.getCustomerById(order.getCustomerId());
        ResponseProduct productResponse = circuitBreakerService.getProductById(order.getProductId());

        if (customerResponse.getCustomerDTO() == null || customerResponse.isError()) {
            throw new CustomerNotFoundException("Unable to fetch customer with ID: " + order.getCustomerId()
                    + ". Reason: " + customerResponse.getErrorMsg());
        }

        if (productResponse.getProductDTO() == null || productResponse.isError()) {
            throw new ProductNotFoundException("Unable to fetch product with ID: " + order.getProductId()
                    + ". Reason: " + productResponse.getErrorMsg());
        }

        BigDecimal totalPrice = productResponse.getProductDTO().getPrice()
                .multiply(BigDecimal.valueOf(order.getQuantity()));

        return OrderMapper.toDTO(
                order,
                customerResponse.getCustomerDTO(),
                productResponse.getProductDTO(),
                totalPrice
        );
    }
}
