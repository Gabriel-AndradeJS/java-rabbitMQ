package com.example.demo.services;

import com.example.demo.config.ProductRabbitConfig;
import com.example.demo.entities.Product;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class RabbitMqServiceTemplate {

    private RabbitTemplate rabbitTemplate;

    public void send(Product product){
        rabbitTemplate.convertAndSend(
                ProductRabbitConfig.EXCHANGE,
                ProductRabbitConfig.PRODUCT_ROUTING_KEY,
                product
        );
    }
}
