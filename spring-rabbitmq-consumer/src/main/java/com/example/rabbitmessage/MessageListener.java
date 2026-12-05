package com.example.rabbitmessage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
class MessageListener {
    private static final Logger log = LoggerFactory.getLogger(MessageListener.class);

    @RabbitListener(queues = MessagingConfig.QUEUE)
    void receive(CustomMessage message) {
        log.info("Message reçu : {}", message);
    }
}
