package com.phamphu.saas.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class OrderItemDTO {

    private String productName;
    private Integer quantity;
    private BigDecimal price;
}
