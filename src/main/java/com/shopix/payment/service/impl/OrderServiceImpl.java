package com.shopix.payment.service.impl;

import com.shopix.payment.entity.Order;
import com.shopix.payment.enums.OrderStatus;
import com.shopix.payment.kafka.KafkaProducerService;
import com.shopix.payment.repository.OrderRepository;
import com.shopix.payment.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final KafkaProducerService kafkaProducerService;

    @Override
    public Optional<Order> updateOrder(String oderId) {
        Optional<Order> order = orderRepository.findById(oderId);
        order.ifPresent(orderEntity -> {
            orderEntity.setOrderStatus(OrderStatus.PAYMENT_CONFIRMED);
            orderRepository.save(orderEntity);
            kafkaProducerService.sendEmail(orderEntity.getCustomerId());
        });

        return Optional.empty();
    }

    @Override
    public Optional<Order> getOrderById(Long orderId) {
        return Optional.empty();
    }

    @Override
    public List<Order> getAllOrders() {
        return List.of();
    }
}
