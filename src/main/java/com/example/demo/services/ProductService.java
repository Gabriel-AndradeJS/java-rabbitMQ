package com.example.demo.services;

import com.example.demo.DTOs.ProductDTO;
import com.example.demo.DTOs.ResponseProductDTO;
import com.example.demo.config.ProductRabbitConfig;
import com.example.demo.entities.Product;
import com.example.demo.mapper.ProductMapper;
import com.example.demo.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class ProductService {

    private ProductMapper productMapper;
    private ProductRepository productRepository;
    private RabbitTemplate rabbitTemplate;
    private RabbitMqServiceTemplate rabbitMqServiceTemplate;

    public ResponseEntity<ResponseProductDTO> saveProduct(ProductDTO productDTO) {

        Product product = productMapper.toEntity(productDTO);

        Product savedProduct = productRepository.save(product);

        rabbitMqServiceTemplate.send(savedProduct);

        ResponseProductDTO responseDTO = productMapper.toReponseDTO(savedProduct);

        return ResponseEntity.ok(responseDTO);
    }

    public ResponseEntity<List<ResponseProductDTO>> getProduct(){
        List<ResponseProductDTO> responseDTO = productMapper.toDTOList(productRepository.findAll());

        return ResponseEntity.ok(responseDTO);
    }


}
