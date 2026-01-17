package com.shopix.payment.service;

import com.shopix.payment.entity.Order;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface OrderService {
    Optional<Order> updateOrder(String oderId);
    Optional<Order> getOrderById(Long orderId);
    List<Order> getAllOrders();
}
