package com.inventoryservice.service;


import com.inventoryservice.dto.InventoryRequestDTO;
import com.inventoryservice.dto.InventoryResponseDTO;

public interface InventoryService {

    InventoryResponseDTO addStock(InventoryRequestDTO dto);

    InventoryResponseDTO checkStock(Long productId);

    InventoryResponseDTO reduceStock(InventoryRequestDTO dto);

    InventoryResponseDTO increaseStock(InventoryRequestDTO dto);
}
