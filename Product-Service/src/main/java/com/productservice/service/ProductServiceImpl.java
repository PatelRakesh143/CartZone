package com.productservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.productservice.dto.ProductMapper;
import com.productservice.dto.ProductRequestDTO;
import com.productservice.dto.ProductResponseDTO;
import com.productservice.model.Product;
import com.productservice.repo.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

	private final ProductRepository repository;

	public ProductServiceImpl(ProductRepository repository) {
		this.repository = repository;
	}

	@Override
	public ProductResponseDTO createProduct(ProductRequestDTO dto) {
		try {
			Product product = ProductMapper.toEntity(dto);
			Product saved = repository.save(product);
			return ProductMapper.toResponse(saved);
		} catch (Exception e) {
			throw new RuntimeException("Error while creating product");
		}
	}

	@Override
	public ProductResponseDTO getProductById(Long id) {
		try {
			Product product = repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
			return ProductMapper.toResponse(product);
		} catch (Exception e) {
			throw new RuntimeException("Error while fetching product with id: " + id);
		}
	}

	@Override
	public List<ProductResponseDTO> getAllProducts() {
		try {
			return repository.findAll().stream().map(ProductMapper::toResponse).collect(Collectors.toList());
		} catch (Exception e) {
			throw new RuntimeException("Error while fetching products");
		}
	}

	@Override
	public ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto) {
		try {
			Product product = repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));

			product.setName(dto.getName());
			product.setDescription(dto.getDescription());
			product.setPrice(dto.getPrice());
			product.setStock(dto.getStock());
			product.setCategory(dto.getCategory());
			product.setBrand(dto.getBrand());

			Product updated = repository.save(product);
			return ProductMapper.toResponse(updated);

		} catch (Exception e) {
			throw new RuntimeException("Error while updating product with id: " + id);
		}
	}

	@Override
	public void deleteProduct(Long id) {
		try {
			repository.deleteById(id);
		} catch (Exception e) {
			throw new RuntimeException("Error while deleting product with id: " + id);
		}
	}

	@Override
	public List<ProductResponseDTO> getProductsByCategory(String category) {
		try {
			return repository.findByCategoryIgnoreCase(category).stream().map(ProductMapper::toResponse).toList();
		} catch (Exception e) {
			throw new RuntimeException("Error while fetching products by category: " + category);
		}
	}

	@Override
	public List<ProductResponseDTO> searchProductsByName(String name) {
		try {
			return repository.findByNameContainingIgnoreCase(name).stream().map(ProductMapper::toResponse).toList();
		} catch (Exception e) {
			throw new RuntimeException("Error while searching products with name: " + name);
		}
	}

}
