package com.phamphu.saas.dto.internal;

import com.phamphu.saas.modal.Product;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Builder
@Getter
public class PreparedOrderItem {
    private Product product;
    private Integer quantity;
    private BigDecimal unitPrice;
}
