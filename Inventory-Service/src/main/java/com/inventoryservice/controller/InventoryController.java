package com.inventoryservice.controller;


import com.inventoryservice.dto.InventoryRequestDTO;
import com.inventoryservice.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> addStock(@RequestBody InventoryRequestDTO dto) {
        try {
            return ResponseEntity.ok(service.addStock(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{productId}")
    public ResponseEntity<?> checkStock(@PathVariable Long productId) {
        try {
            return ResponseEntity.ok(service.checkStock(productId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/reduce")
    public ResponseEntity<?> reduceStock(@RequestBody InventoryRequestDTO dto) {
        try {
            return ResponseEntity.ok(service.reduceStock(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/add")
    public ResponseEntity<?> increaseStock(@RequestBody InventoryRequestDTO dto) {
        try {
            return ResponseEntity.ok(service.increaseStock(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
