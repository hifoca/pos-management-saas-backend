package com.phamphu.saas.mapper;

import com.phamphu.saas.dto.response.ProductDTO;
import com.phamphu.saas.modal.Product;

public class ProductMapper {

    public static ProductDTO toDTO(Product product){
        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .mrp(product.getMrp())
                .sellingPrice(product.getSellingPrice())
                .image(product.getImage())
                .build();
    }
}
