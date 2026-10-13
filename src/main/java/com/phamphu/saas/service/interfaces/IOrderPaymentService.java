package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.dto.response.CheckoutResponse;
import com.phamphu.saas.modal.Order;
import com.phamphu.saas.modal.StorePaymentConfig;

public interface IOrderPaymentService {

    /**
     * Sinh nội dung chuyển khoản cho đơn hàng và trả về QR để khách quét.
     * Gọi từ OrderService sau khi đơn hàng QR đã được lưu.
     */
    CheckoutResponse createQrPayment(Order order, StorePaymentConfig storePaymentConfig);

    /**
     * Xác nhận đơn hàng đã được thanh toán, gọi từ webhook của cổng thanh toán.
     *
     * @param paymentContent nội dung chuyển khoản, dùng để tìm lại đơn hàng
     * @param amount         số tiền thực nhận, phải khớp với tổng tiền đơn hàng
     * @param referenceCode  mã giao dịch của ngân hàng
     * @param transactionId  mã giao dịch của cổng thanh toán
     */
    void confirmPayment(String paymentContent, Double amount, String referenceCode, String transactionId);
}
