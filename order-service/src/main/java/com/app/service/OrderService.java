package com.app.service;

import java.util.List;

import com.app.dto.OrderDTO;
import com.app.entity.Order;

public interface OrderService {

	OrderDTO placeOrder(Order order);
	List<OrderDTO> getAllOrders();
	OrderDTO getOrderById(Long id);

}
