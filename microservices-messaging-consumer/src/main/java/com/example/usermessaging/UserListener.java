package com.example.usermessaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
class UserListener {
    private final UserRepository users;

    UserListener(UserRepository users) {
        this.users = users;
    }

    @RabbitListener(queues = MessagingConfig.QUEUE)
    void receive(UserMessage message) {
        users.save(new StoredUser(message.userId(), message.userName()));
    }
}
