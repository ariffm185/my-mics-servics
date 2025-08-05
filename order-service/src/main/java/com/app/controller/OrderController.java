package com.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.OrderDTO;
import com.app.entity.Order;
import com.app.service.OrderServiceImpl;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderServiceImpl orderServiceImpl;

    public OrderController(OrderServiceImpl orderServiceImpl) {
        this.orderServiceImpl = orderServiceImpl;
    }

    // Create a new order
    @PostMapping("/create")
    public ResponseEntity<OrderDTO> placeOrder(@Valid @RequestBody Order order) {
        OrderDTO createdOrder = orderServiceImpl.placeOrder(order);
        return ResponseEntity.ok(createdOrder);
    }

    // Get all orders
    @GetMapping("/all")
    public ResponseEntity<List<OrderDTO>> getAllOrders() {
        List<OrderDTO> orders = orderServiceImpl.getAllOrders();
        return ResponseEntity.ok(orders);
    }
    
    // Get order by ID
    @GetMapping("/{id}")
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long id) {
        OrderDTO orderDTO = orderServiceImpl.getOrderById(id);
        return ResponseEntity.ok(orderDTO);
    }
}
