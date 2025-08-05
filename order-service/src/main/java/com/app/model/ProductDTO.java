package com.app.model;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ProductDTO {

	    private Long id;

	    @NotBlank(message = "Product name must not be blank")
	    @Size(min = 3, max = 20, message = "Product name must be between 3 and 20 characters")
	    private String name;

	    @NotNull(message = "Price must not be null")
	    @DecimalMin(value = "0.00", inclusive = true, message = "Price must be at least 0.00")
	    @Digits(integer = 8, fraction = 2, message = "Price must have up to 10 digits and 2 decimal places")
	    private BigDecimal price;

	    // Getters and Setters
	   
	}

