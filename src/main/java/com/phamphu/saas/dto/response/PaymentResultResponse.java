package com.phamphu.saas.dto.response;

import lombok.Builder;
import lombok.Getter;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
public class PaymentResultResponse {
    private String invoiceNumber;
    private BigDecimal totalAmount;
    private Double subtotalAmount;
    private Integer pointsUsed;
    private List<OrderItemDTO> items;





}
