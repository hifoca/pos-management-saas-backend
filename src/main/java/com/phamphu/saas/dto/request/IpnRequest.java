package com.phamphu.saas.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class IpnRequest {
    private Long timestamp;
    private String notificationType;
    private OrderInfo order;
    private TransactionInfo transaction;
    private CustomerInfo customer;          // có thể null

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class OrderInfo {
        private String id;
        private String orderId;
        private String orderStatus;
        private String orderCurrency;
        private BigDecimal orderAmount;
        private String orderInvoiceNumber;
        private String orderDescription;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class TransactionInfo {
        private String id;
        private String paymentMethod;
        private String transactionId;
        private String transactionType;

        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        private LocalDateTime transactionDate;

        private String transactionStatus;
        private BigDecimal transactionAmount;
        private String transactionCurrency;

        // Các field thẻ: chỉ có với thanh toán thẻ, QR chuyển khoản sẽ là null
        private String authenticationStatus;
        private String cardNumber;
        private String cardHolderName;
        private String cardExpiry;
        private String cardFundingMethod;
        private String cardBrand;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class CustomerInfo {
        private String id;
        private String customerId;
    }
}
