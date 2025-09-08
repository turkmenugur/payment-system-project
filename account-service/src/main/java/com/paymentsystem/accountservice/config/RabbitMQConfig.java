package com.paymentsystem.accountservice.config;

import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * This class provides the configuration for RabbitMQ message queues used by the account-service.
 * It ensures that the necessary queues are defined and made available as Spring beans.
 */
@Configuration
public class RabbitMQConfig {

    @Value("${rabbitmq.queue.user-created}")
    private String userCreatedQueueName;

    /**
     * Defines a Spring bean for the 'user-created' message queue.
     * This method automatically creates the queue in RabbitMQ if it doesn't already exist.
     * The `durable=false` parameter means the queue will not survive a broker restart.
     *
     * @return A new Queue object configured with the specified name.
     */
    @Bean
    public Queue userCreatedQueue() {
        return new Queue(userCreatedQueueName, false);
    }
}
