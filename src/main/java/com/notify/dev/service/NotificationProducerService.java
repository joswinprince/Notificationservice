package com.notify.dev.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationProducerService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationProducerService.class);

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String topic = "notification-topic";

    public NotificationProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendNotification(String message) {
        logger.info("Sending notification message to Kafka: {}", message);
        kafkaTemplate.send(topic, message);
    }
}
