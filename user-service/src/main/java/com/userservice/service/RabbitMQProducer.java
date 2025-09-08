package com.userservice.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * The RabbitMQProducer service is responsible for sending events to a message queue.
 * This class facilitates asynchronous communication between microservices.
 */
@Service
public class RabbitMQProducer{
    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.queue.user-created}")
    private String userCreatedQueueName;

    public RabbitMQProducer(RabbitTemplate rabbitTemplate){
        this.rabbitTemplate = rabbitTemplate;
    }

    /**
     * Sends a message with the user's unique ID to the message queue
     * when a new user is created. This message is then consumed by the
     * account-service to trigger automatic account creation.
     *
     * @param userId The unique ID of the user to be sent as a message.
     */
    public void sendUserCreatedMessage(String userId){
        System.out.println("Sending user created message: " + userId);
        rabbitTemplate.convertAndSend(userCreatedQueueName, userId);
    }
}
