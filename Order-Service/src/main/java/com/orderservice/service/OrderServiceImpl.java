package com.orderservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.orderservice.dto.InventoryRequestDTO;
import com.orderservice.dto.InventoryResponseDTO;
import com.orderservice.dto.OrderRequestDTO;
import com.orderservice.dto.OrderResponseDTO;
import com.orderservice.feign.InventoryClient;
import com.orderservice.model.Order;
import com.orderservice.repo.OrderRepository;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository repository;
    private final InventoryClient inventoryClient;

    public OrderServiceImpl(OrderRepository repository,
                            InventoryClient inventoryClient) {
        this.repository = repository;
        this.inventoryClient = inventoryClient;
    }

    @Override
    public OrderResponseDTO placeOrder(OrderRequestDTO dto) {
        try {
            InventoryResponseDTO stock =
                    inventoryClient.checkStock(dto.getProductId());

            if (!stock.getAvailable() || stock.getStock() < dto.getQuantity()) {
                throw new RuntimeException("Product out of stock");
            }

            InventoryRequestDTO invReq = new InventoryRequestDTO();
            invReq.setProductId(dto.getProductId());
            invReq.setQuantity(dto.getQuantity());

            inventoryClient.reduceStock(invReq);

            Order order = new Order();
            order.setUserId(dto.getUserId());
            order.setProductId(dto.getProductId());
            order.setQuantity(dto.getQuantity());
            order.setTotalPrice(dto.getPrice() * dto.getQuantity());
            order.setStatus("CONFIRMED");

            Order saved = repository.save(order);

            OrderResponseDTO response = new OrderResponseDTO();
            response.setOrderId(saved.getId());
            response.setStatus(saved.getStatus());
            response.setTotalPrice(saved.getTotalPrice());

            return response;

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public OrderResponseDTO getOrder(Long orderId) {
        Order order = repository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setOrderId(order.getId());
        dto.setStatus(order.getStatus());
        dto.setTotalPrice(order.getTotalPrice());

        return dto;
    }

    @Override
    public List<?> getOrdersByUser(Long userId) {
        return repository.findByUserId(userId);
    }
}
