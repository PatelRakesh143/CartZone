package com.inventoryservice.service;


import org.springframework.stereotype.Service;

import com.inventoryservice.dto.InventoryRequestDTO;
import com.inventoryservice.dto.InventoryResponseDTO;
import com.inventoryservice.model.Inventory;
import com.inventoryservice.repo.InventoryRepository;

@Service
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository repository;

    public InventoryServiceImpl(InventoryRepository repository) {
        this.repository = repository;
    }

    @Override
    public InventoryResponseDTO addStock(InventoryRequestDTO dto) {
        try {
            Inventory inventory = new Inventory(dto.getProductId(), dto.getQuantity());
            Inventory saved = repository.save(inventory);
            return mapResponse(saved);
        } catch (Exception e) {
            throw new RuntimeException("Error while adding stock");
        }
    }

    @Override
    public InventoryResponseDTO checkStock(Long productId) {
        try {
            Inventory inventory = repository.findByProductId(productId)
                    .orElseThrow(() -> new RuntimeException("Product not found in inventory"));
            return mapResponse(inventory);
        } catch (Exception e) {
            throw new RuntimeException("Error while checking stock");
        }
    }

    @Override
    public InventoryResponseDTO reduceStock(InventoryRequestDTO dto) {
        try {
            Inventory inventory = repository.findByProductId(dto.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            if (inventory.getStock() < dto.getQuantity()) {
                throw new RuntimeException("Insufficient stock");
            }

            inventory.setStock(inventory.getStock() - dto.getQuantity());
            return mapResponse(repository.save(inventory));

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public InventoryResponseDTO increaseStock(InventoryRequestDTO dto) {
        try {
            Inventory inventory = repository.findByProductId(dto.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            inventory.setStock(inventory.getStock() + dto.getQuantity());
            return mapResponse(repository.save(inventory));

        } catch (Exception e) {
            throw new RuntimeException("Error while increasing stock");
        }
    }

    private InventoryResponseDTO mapResponse(Inventory inventory) {
        InventoryResponseDTO dto = new InventoryResponseDTO();
        dto.setProductId(inventory.getProductId());
        dto.setStock(inventory.getStock());
        dto.setAvailable(inventory.getStock() > 0);
        return dto;
    }
}
