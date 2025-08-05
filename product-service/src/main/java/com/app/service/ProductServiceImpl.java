package com.app.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.app.dto.ProductDTO;
import com.app.entity.Product;
import com.app.exception.ProductNotFoundException;
import com.app.mapper.ProductMapper;
import com.app.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductDTO createProduct(ProductDTO productDTO) {
        Product product = ProductMapper.toEntity(productDTO);
        Product saved = productRepository.save(product);
        return ProductMapper.toDTO(saved);
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(ProductMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + id));
        return ProductMapper.toDTO(product);
    }

    @Override
    public ProductDTO updateProduct(ProductDTO productDTO, Long id) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + id));

        existing.setName(productDTO.getName());
        existing.setPrice(productDTO.getPrice());

        Product updated = productRepository.save(existing);
        return ProductMapper.toDTO(updated);
    }

    @Override
    public void deleteProductById(Long id) {
    	   Product existing = productRepository.findById(id)
                   .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + id));

        productRepository.delete(existing);
    }

    @Override
    public void deleteAllProducts() {
        productRepository.deleteAll();
    }
}
