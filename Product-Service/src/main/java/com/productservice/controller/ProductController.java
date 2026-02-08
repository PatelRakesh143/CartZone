package com.productservice.controller;

import com.productservice.dto.ProductRequestDTO;
import com.productservice.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

	private final ProductService service;

	public ProductController(ProductService service) {
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<?> createProduct(@RequestBody ProductRequestDTO dto) {
		try {
			return ResponseEntity.ok(service.createProduct(dto));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getProduct(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(service.getProductById(id));
		} catch (Exception e) {
			return ResponseEntity.status(404).body(e.getMessage());
		}
	}

	@GetMapping
	public ResponseEntity<?> getAllProducts() {
		try {
			return ResponseEntity.ok(service.getAllProducts());
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> updateProduct(@PathVariable Long id, @RequestBody ProductRequestDTO dto) {
		try {
			return ResponseEntity.ok(service.updateProduct(id, dto));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
		try {
			service.deleteProduct(id);
			return ResponseEntity.ok("Product deleted successfully");
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	@GetMapping("/category/{category}")
	public ResponseEntity<?> getProductsByCategory(@PathVariable String category) {
		try {
			return ResponseEntity.ok(service.getProductsByCategory(category));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	@GetMapping("/search")
	public ResponseEntity<?> searchProducts(@RequestParam String name) {
		try {
			return ResponseEntity.ok(service.searchProductsByName(name));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

}
