package com.example.demo.controllers;


import com.example.demo.DTOs.ProductDTO;
import com.example.demo.DTOs.ResponseProductDTO;
import com.example.demo.entities.Product;
import com.example.demo.services.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/products")
public class ProductController {

    private ProductService productService;

    @GetMapping
    public ResponseEntity<List<ResponseProductDTO>> getProducts() {
        return this.productService.getProduct();
    }

    @PostMapping
    public ResponseEntity<ResponseProductDTO> createProduct(@RequestBody ProductDTO productDTO) {
        return this.productService.saveProduct(productDTO);
    }
}
