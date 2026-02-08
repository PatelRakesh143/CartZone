package com.orderservice.feign;

import com.orderservice.dto.InventoryRequestDTO;
import com.orderservice.dto.InventoryResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "inventory-service")
public interface InventoryClient {

    @GetMapping("/inventory/{productId}")
    InventoryResponseDTO checkStock(@PathVariable Long productId);

    @PutMapping("/inventory/reduce")
    InventoryResponseDTO reduceStock(@RequestBody InventoryRequestDTO dto);
}
