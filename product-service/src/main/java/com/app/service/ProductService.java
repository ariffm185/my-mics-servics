package com.app.service;

import com.app.dto.ProductDTO;
import java.util.List;

public interface ProductService {

    ProductDTO createProduct(ProductDTO productDTO);
    List<ProductDTO> getAllProducts();
    ProductDTO getProductById(Long id);
    ProductDTO updateProduct(ProductDTO productDTO, Long id);
    void deleteProductById(Long id);
    void deleteAllProducts();
}
