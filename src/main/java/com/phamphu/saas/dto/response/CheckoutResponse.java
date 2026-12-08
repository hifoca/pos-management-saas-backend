package com.phamphu.saas.dto.response;

import com.phamphu.saas.enums.PaymentStatus;
import com.phamphu.saas.enums.PaymentType;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Map;
@Builder
@Getter
public class CheckoutResponse {
    private String invoiceNumber;
    private BigDecimal totalAmount;
    private PaymentType paymentType;
    private PaymentStatus paymentStatus;
    private String checkoutUrl;
    private Map<String, String> signedFields;
}
