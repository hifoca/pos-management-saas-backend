package com.phamphu.saas.dto.response;

import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private Double mrp;
    private Double sellingPrice;
    private String image;
    private Integer stockQuantity;


}
