package com.orderservice.service;

import com.orderservice.dto.OrderRequestDTO;
import com.orderservice.dto.OrderResponseDTO;

import java.util.List;

public interface OrderService {

    OrderResponseDTO placeOrder(OrderRequestDTO dto);

    OrderResponseDTO getOrder(Long orderId);

    List<?> getOrdersByUser(Long userId);
}
