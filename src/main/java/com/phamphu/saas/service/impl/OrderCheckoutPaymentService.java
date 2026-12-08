package com.phamphu.saas.service.impl;


import com.phamphu.saas.configuration.PointConstants;
import com.phamphu.saas.dto.request.IpnRequest;
import com.phamphu.saas.dto.response.ResponseData;
import com.phamphu.saas.enums.OrderStatus;
import com.phamphu.saas.enums.PointTransactionType;
import com.phamphu.saas.modal.OrderPayment;
import com.phamphu.saas.service.interfaces.*;

import com.phamphu.saas.dto.response.CheckoutResponse;
import com.phamphu.saas.enums.PaymentStatus;
import com.phamphu.saas.enums.PaymentType;
import com.phamphu.saas.modal.Order;
import com.phamphu.saas.modal.StorePaymentConfig;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.*;

@Service
@RequiredArgsConstructor
public class OrderCheckoutPaymentService implements IOrderCheckoutPaymentService {

    private final PaymentSecretCryptoService paymentSecretCryptoService;
    private final IOrderService orderService;
    private final IStorePaymentConfigService storePaymentConfigService;
    private final IOrderPaymentService orderPaymentService;
    private final IIventoryService iventoryService;
    private final ICustomerService customerService;
    private final ICustomerPointTransactionService customerPointTransactionService;
    private final PaymentSecurityService paymentSecurityService;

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
        signedFields.put("payment_method", "BANK_TRANSFER");
        signedFields.put("success_url", "https://3da2-117-5-147-108.ngrok-free.app/payment/status/success?invoice=" + order.getInvoiceNumber());
        signedFields.put("error_url", "https://3da2-117-5-147-108.ngrok-free.app/payment/status/error?invoice=" + order.getInvoiceNumber());
        signedFields.put("cancel_url", "https://3da2-117-5-147-108.ngrok-free.app/payment/status/cancel?invoice=" + order.getInvoiceNumber());
        signedFields.put("signature", paymentSecurityService.sign(paymentSecretCryptoService.decrypt(storePaymentConfig.getSecretKeyMerchant()), signedFields));


        return CheckoutResponse.builder()
                .invoiceNumber(order.getInvoiceNumber())
                .paymentStatus(PaymentStatus.PENDING)
                .paymentType(PaymentType.QR)
                .totalAmount(order.getTotalAmount())
                .checkoutUrl(checkoutUrl)
                .signedFields(signedFields)
                .build();




    }

    @Override
    @Transactional
    public ResponseData<?> confirmPayment(String secretKey, IpnRequest ipnRequest) {
        //Tìm stcretore để lấy ra s: rồi so sánh với scret cổng thanh toán đưa với cái mình lưu trong hệ thống.
        String invoiceNumber = ipnRequest.getOrder().getOrderInvoiceNumber();
        Order order = orderService.getOrderByInvoiceNumber(invoiceNumber);
        StorePaymentConfig storePaymentConfig =  storePaymentConfigService.getPaymentSettingByStore(order.getStore());
        if(!secretKey.equals(paymentSecretCryptoService.decrypt(storePaymentConfig.getSecretKeyWebhooks()))){
            return new ResponseData<>("Unauthorized", null , HttpStatus.UNAUTHORIZED.value());

        }

        //Xác nhận đúng thông báo trả về như thế này thì mới xử lý
        if(ipnRequest.getNotificationType().equals("ORDER_PAID")){

            //Xác định tiếp: Đơn hàng này đã xử lý chưa.
            //Xử lý rồi thì tức là OrderSatus: là COMPLETED & tồn tại mã ID mà bên Payment gateway gửi rồi & Payment Status đã thành công

            //Đã xử lý rồi
            OrderPayment orderPayment = orderPaymentService.getOrderPaymentByOrder(order);
            if(orderPayment.getPaymentStatus() == PaymentStatus.SUCCESS && orderPayment.getTransactionId() != null && order.getOrderStatus()  == OrderStatus.COMPLETED){
                return new ResponseData<>("Payment already processed", null, HttpStatus.OK.value());
            }

            if(ipnRequest.getTransaction().getTransactionAmount().compareTo(order.getTotalAmount()) != 0){
                throw new RuntimeException("Payment amount mismatch");

            }


                //Chèn thông tin vào orderpayment: DONE
            orderPaymentService.savePaymentGatewayResponse(ipnRequest, order);


            //Xử lý đơn: trừ tồn kho
            //=>update bên bảng inventory: cần branchId, orderId
            iventoryService.confirmStock(order.getBranch().getId(), order.getId());



            // trừ điểm và cộng điểm cho những đơn mà dùng điểm tích lũy thôi
            //=> Mang customer, mang point => sang bên customer để xử lý.
            if(order.getPointsUsed() != 0){
                customerService.redeemCustomerPoints(order.getCustomer().getId(), order.getPointsUsed());

                // ghi lại lịch sử điểm.
                //=>Lấy ra số point đã sử dụng, orderId, customer id, Type nào
                customerPointTransactionService.processOrderPoints(order.getCustomer(), PointConstants.POINTS_PER_PURCHASE, order, PointTransactionType.EARN);
                customerPointTransactionService.processOrderPoints(order.getCustomer(), order.getPointsUsed(), order, PointTransactionType.REDEEM);


            }

            //Cập nhật lại trạng thái order: completed
            orderService.updateOrderStatus(order, OrderStatus.COMPLETED);

            return new ResponseData<>("Payment confirmed", null, HttpStatus.OK.value());
        }
        return new ResponseData<>(
                "Notification type not supported",
                null,
                HttpStatus.OK.value()
        );





    }










}
