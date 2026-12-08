package com.phamphu.saas.dto.internal;

import com.phamphu.saas.modal.Customer;
import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.math.BigDecimal;
@Builder
@Getter
public class PreparedOrder {
    private Customer customer;
    private List<PreparedOrderItem> items;
    private Double subtotalAmount;
    private Integer pointsUsed;
    private Double discountAmount;
    private BigDecimal totalAmount;
}
