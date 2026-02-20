package com.intelliaTech.Kafka1.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "test-topic", groupId = "basic-group")
    public void listen(String message) {
        System.out.println("Consumed: " + message);
    }
}
