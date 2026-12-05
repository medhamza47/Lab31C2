package com.example.usermessaging;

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

    @PostMapping("/api/produce")
    @ResponseStatus(HttpStatus.ACCEPTED)
    void publish(@Valid @RequestBody Input input) {
        rabbit.convertAndSend(MessagingConfig.EXCHANGE, MessagingConfig.KEY, new UserMessage(input.userId(), input.userName()));
    }

    record Input(@NotBlank @Size(max = 100) String userId, @NotBlank @Size(max = 120) String userName) { }
}
