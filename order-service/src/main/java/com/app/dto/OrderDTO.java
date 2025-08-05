package com.app.dto;

import java.math.BigDecimal;

import com.app.model.CustomerDTO;
import com.app.model.ProductDTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDTO {
    private Long id;
    private CustomerDTO customer;
    private ProductDTO product;
    private Integer quantity;
    private BigDecimal totalPrice;
}
