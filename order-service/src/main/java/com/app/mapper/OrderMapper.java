package com.app.mapper;

import java.math.BigDecimal;

import com.app.dto.OrderDTO;
import com.app.entity.Order;
import com.app.model.CustomerDTO;
import com.app.model.ProductDTO;

public class OrderMapper {

    // Convert Entity to DTO — calculate totalPrice separately and pass it in
    public static OrderDTO toDTO(Order order, CustomerDTO customer, ProductDTO product, BigDecimal totalPrice) {
        if (order == null) return null;

        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setCustomer(customer);
        dto.setProduct(product);
        dto.setQuantity(order.getQuantity());
        dto.setTotalPrice(totalPrice); // Only in DTO

        return dto;
    }

    // Convert DTO to Entity — don't set totalPrice
    public static Order toEntity(OrderDTO dto) {
        if (dto == null) return null;

        Order order = new Order();
        order.setCustomerId(dto.getCustomer().getId());
        order.setProductId(dto.getProduct().getId());
        order.setQuantity(dto.getQuantity());
        // ❌ Don't set totalPrice because it's not in the entity anymore

        return order;
    }
}
