package com.phamphu.saas.service.impl;

import com.phamphu.saas.dto.response.SubscriptionCheckoutResponse;
import com.phamphu.saas.enums.PaymentStatus;
import com.phamphu.saas.enums.PaymentType;
import com.phamphu.saas.modal.Subscription;
import com.phamphu.saas.modal.SubscriptionPayment;
import com.phamphu.saas.service.interfaces.ISubscriptionCheckoutPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SubscriptionCheckoutPaymentService implements ISubscriptionCheckoutPaymentService {

    @Value("${sepay.merchant-id}")
    private String merchantId;

    @Value("${sepay.secret-key}")
    private String secretKeyMerchant;



    @Value("${sepay.checkout-url}")
    private String checkoutUrl;

    private final PaymentSecurityService paymentSecurityService;



    //
    //Có những chỗ sau cần linh hoạt: order_amount, mô tả

    @Override
    public SubscriptionCheckoutResponse createQrPayment(Subscription subscription) {


        Map<String, String> signedFields = new LinkedHashMap<>();
        signedFields.put("order_amount", subscription.getSubscriptionPlan().getPrice().toPlainString());
        signedFields.put("merchant", merchantId);
        signedFields.put("currency", "VND");
        signedFields.put("operation", "PURCHASE");
        signedFields.put("order_description",  "Thanh toán gói Subscription: " + subscription.getSubscriptionPlan().getName());
        signedFields.put("order_invoice_number", subscription.getOrderNumber());
        signedFields.put("payment_method", "BANK_TRANSFER");
        signedFields.put("success_url",
                "https://3da2-117-5-147-108.ngrok-free.app/subscription/payment/status/success?invoice="
                        + subscription.getOrderNumber());

        signedFields.put("error_url",
                "https://3da2-117-5-147-108.ngrok-free.app/subscription/payment/status/error?invoice="
                        + subscription.getOrderNumber());

        signedFields.put("cancel_url",
                "https://3da2-117-5-147-108.ngrok-free.app/subscription/payment/status/cancel?invoice="
                        + subscription.getOrderNumber());
        signedFields.put("signature", paymentSecurityService.sign(secretKeyMerchant, signedFields));

        return SubscriptionCheckoutResponse.builder()
                .paymentStatus(PaymentStatus.PENDING)
                .totalAmount(subscription.getSubscriptionPlan().getPrice())
                .orderNumber(subscription.getOrderNumber())
                .paymentType(PaymentType.QR)
                .checkoutUrl(checkoutUrl)
                .signedFields(signedFields)
                .build();




    }
}
