package com.example.demo.mapper;

import com.example.demo.DTOs.ProductDTO;
import com.example.demo.DTOs.ResponseProductDTO;
import com.example.demo.entities.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDTO toDTO(Product product);

    Product toEntity(ProductDTO dto);

    ResponseProductDTO toReponseDTO(Product product);

    List<ResponseProductDTO> toDTOList(List<Product> products);
}
