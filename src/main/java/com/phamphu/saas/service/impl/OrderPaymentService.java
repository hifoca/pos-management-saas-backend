package com.phamphu.saas.service.impl;


import com.phamphu.saas.dto.response.CheckoutResponse;
import com.phamphu.saas.enums.PaymentStatus;
import com.phamphu.saas.enums.PaymentType;
import com.phamphu.saas.modal.Order;
import com.phamphu.saas.modal.StorePaymentConfig;
import com.phamphu.saas.service.interfaces.IOrderPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OrderPaymentService implements IOrderPaymentService {

    private final PaymentSecretCryptoService paymentSecretCryptoService;

    @Value("${sepay.checkout-url}")
    private String checkoutUrl;

    @Override
    public CheckoutResponse createQrPayment(Order order, StorePaymentConfig storePaymentConfig) {
        Map<String, String> signedFields = new LinkedHashMap<>();
        signedFields.put("order_amount", order.getTotalAmount().toPlainString());
        signedFields.put("merchant", storePaymentConfig.getMerchantId());
        signedFields.put("currency", "VND");
        signedFields.put("operation", "PURCHASE");
        signedFields.put("order_description", "Thanh toán cho đơn hàng: " + order.getInvoiceNumber());
        signedFields.put("order_invoice_number", order.getInvoiceNumber());
        signedFields.put("customer_id", order.getCustomer().getId().toString());
        signedFields.put("payment_method", "BANK_TRANSFER");
        signedFields.put("success_url", "https://3da2-117-5-147-108.ngrok-free.app/success");
        signedFields.put("error_url", "https://3da2-117-5-147-108.ngrok-free.app/error");
        signedFields.put("cancel_url", "https://3da2-117-5-147-108.ngrok-free.app/cancel");
        signedFields.put("signature", sign(paymentSecretCryptoService.decrypt(storePaymentConfig.getSecretKeyEncrypted()), signedFields));

        return CheckoutResponse.builder()
                .invoiceNumber(order.getInvoiceNumber())
                .paymentStatus(PaymentStatus.PENDING)
                .paymentType(PaymentType.QR)
                .totalAmount(order.getTotalAmount())
                .checkoutUrl(checkoutUrl)
                .signedFields(signedFields)
                .build();




    }

    private String sign(String secretKeyMerchant, Map<String, String> fields){

        //Bước 1: ghép chuỗi field=value, nối bằng dấu phẩy
        StringBuilder signedText = new StringBuilder();
        int total = fields.size();   // tổng số field trong map
        int count = 0;
        for (Map.Entry<String, String> entry: fields.entrySet()){
            count++;
            signedText.append(entry.getKey()).append("=").append(entry.getValue());
            if(count < total){
                signedText.append(",");
            }
        }

        try {
            // Bước 2: HMAC-SHA256 bằng secret key của merchant
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(
                    secretKeyMerchant.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] raw = mac.doFinal(signedText.toString().getBytes(StandardCharsets.UTF_8));

            // Bước 3: Base64
            return Base64.getEncoder().encodeToString(raw);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Không tạo được chữ ký SePay", e);
        }



    }

    @Override
    public void confirmPayment(String paymentContent, Double amount, String referenceCode, String transactionId) {

    }
}
