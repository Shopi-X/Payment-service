package com.shopix.payment.kafka;

import com.shopix.payment.dto.OrderUpdateRequest;
import com.shopix.payment.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaConsumerService {
    private final OrderService orderService;

    @KafkaListener(
            topics = "order.update.topic",
            groupId = "order-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(OrderUpdateRequest request) {
        System.out.println("🔥 Received OrderUpdate from Kafka: " + request);
        orderService.updateOrder(request.getOrderId());
    }
}
