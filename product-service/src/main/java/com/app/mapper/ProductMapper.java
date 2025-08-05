package com.app.mapper;

import com.app.dto.ProductDTO;
import com.app.entity.Product;

public class ProductMapper {

    public static ProductDTO toDTO(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        return dto;
    }

    public static Product toEntity(ProductDTO dto) {
        Product product = new Product();
        product.setId(dto.getId()); // Optional: omit for create flow
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        return product;
    }
}
