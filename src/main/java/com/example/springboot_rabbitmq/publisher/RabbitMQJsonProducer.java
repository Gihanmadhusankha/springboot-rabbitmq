package com.example.springboot_rabbitmq.publisher;

import com.example.springboot_rabbitmq.dto.User;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
public class RabbitMQJsonProducer {

    @org.springframework.beans.factory.annotation.Value("${rabbitmq.exchange.name}")
    private String exchange;


    @Value(("${rabbitmq.routing.key.json}"))
    private String jsonRoutingKey;

    private static final Logger LOGGER = Logger.getLogger(RabbitMQJsonProducer.class.getName());

    private RabbitTemplate rabbitTemplate;

    public RabbitMQJsonProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendJsonMessage(User user) {
        LOGGER.info(String.format(" Json Message sent -> %s", user.toString()));
        rabbitTemplate.convertAndSend(exchange, jsonRoutingKey, user);
    }
}
