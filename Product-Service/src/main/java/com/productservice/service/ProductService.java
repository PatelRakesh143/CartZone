package com.productservice.service;

import com.productservice.dto.ProductRequestDTO;
import com.productservice.dto.ProductResponseDTO;

import java.util.List;

public interface ProductService {

    ProductResponseDTO createProduct(ProductRequestDTO dto);

    ProductResponseDTO getProductById(Long id);

    List<ProductResponseDTO> getAllProducts();

    ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto);
    List<ProductResponseDTO> getProductsByCategory(String category);

    List<ProductResponseDTO> searchProductsByName(String name);

    void deleteProduct(Long id);
}
