package com.phamphu.saas.enums;

public enum OrderStatus {
    PENDING_PAYMENT, // đã tạo đơn QR, đang chờ thanh toán
    COMPLETED,      // đã thanh toán xong, đơn hoàn tất
    CANCELLED,      // hủy đơn trước khi thanh toán hoặc timeout QR
    REFUNDED        // đơn đã hoàn tiền
}
