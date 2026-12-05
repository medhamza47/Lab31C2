package com.example.rabbitmessage;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
class PublishController {
    private final RabbitTemplate rabbit;

    PublishController(RabbitTemplate rabbit) {
        this.rabbit = rabbit;
    }

    @PostMapping("/publish")
    @ResponseStatus(HttpStatus.ACCEPTED)
    void publish(@Valid @RequestBody Input input) {
        rabbit.convertAndSend(MessagingConfig.EXCHANGE, MessagingConfig.KEY, new CustomMessage(java.util.UUID.randomUUID().toString(), input.message(), java.time.Instant.now()));
    }

    record Input(@NotBlank String message) { }
}
