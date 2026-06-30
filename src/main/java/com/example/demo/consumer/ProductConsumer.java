package com.example.demo.consumer;

import com.example.demo.entities.Product;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ProductConsumer {

    @RabbitListener(queues = "product.queue")
    public void receive(Product product) {

        System.out.println("Produto recebido:");
        System.out.println("ID: " + product.getId());
        System.out.println("Nome: " + product.getName());
        System.out.println("Descrição: " + product.getDescription());
        System.out.println("Preço: " + product.getPrice());
    }
}