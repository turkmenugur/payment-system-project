package com.paymentsystem.accountservice.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
 * This class acts as a message consumer, listening for new user creation events from RabbitMQ.
 * It is responsible for handling these events by calling the appropriate service methods.
 */
@Component
public class RabbitMQConsumer {
    private final AccountService accountService;

    public RabbitMQConsumer(AccountService accountService) {
        this.accountService = accountService;
    }

    @RabbitListener(queues = "${rabbitmq.queue.user-created}")
    public void receiveUserCreatedMessage(String userId){
        System.out.println("Received user created message: " + userId);
        accountService.createAccount(userId);
    }
}
