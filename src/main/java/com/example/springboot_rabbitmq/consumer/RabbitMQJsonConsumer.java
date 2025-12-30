package com.example.springboot_rabbitmq.consumer;

import com.example.springboot_rabbitmq.dto.User;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
public class RabbitMQJsonConsumer {
    private static final Logger LOGGER= Logger.getLogger(RabbitMQJsonConsumer.class.getName());

    @RabbitListener(queues = "${rabbitmq.queue.json.name}")
    public void consumeJsonMessage(User user ){
        LOGGER.info(String.format(" Json Message received -> %s",user.toString()));
    }
}
