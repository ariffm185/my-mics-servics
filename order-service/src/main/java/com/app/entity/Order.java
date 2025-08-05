package com.app.entity;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Entity
@Data
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Customer ID is required")
    private Long customerId;

    @NotNull(message = "Product ID is required")
    private Long productId;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Minimum quantity is 1")
    private Integer quantity;

    @NotNull(message = "Order Date is required")
    private LocalDate orderDate;

	/*
	 * @NotNull(message = "Total Price is required")
	 * 
	 * @DecimalMin(value = "0.00", inclusive = true)
	 * 
	 * @Digits(integer = 6, fraction = 2)
	 * 
	 * @Column(precision = 8, scale = 2) private BigDecimal totalPrice;
	 */
}
