package com.phamphu.saas.modal;

import com.phamphu.saas.enums.PaymentGateway;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "store_payment_configs")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StorePaymentConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Mỗi cửa hàng có một cấu hình thanh toán
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false, unique = true)
    private Store store;

    // Cổng thanh toán cửa hàng sử dụng, ví dụ SEPAY
    @Enumerated(EnumType.STRING)
    @Column(name = "payment_gateway")
    private PaymentGateway paymentGateway;

    // Mã ngân hàng, ví dụ mã viết tắt của ngân hàng
    @Column(name = "bank_code", length = 50)
    private String bankCode;

    // Mã BIN ngân hàng dùng khi tạo QR
    @Column(name = "bank_bin", length = 20)
    private String bankBin;

    // Số tài khoản nhận tiền của cửa hàng
    // Dùng String để giữ được số 0 ở đầu
    @Column(name = "account_number", length = 50)
    private String accountNumber;

    // Tên chủ tài khoản ngân hàng
    @Column(name = "account_name", length = 255)
    private String accountName;



    // Client ID hoặc client key theo yêu cầu của nhà cung cấp
    @Column(name = "merchant_id", length = 255)
    private String merchantId;



    // Secret key dùng để ký/xác thực theo giao thức nhà cung cấp
    // Lưu giá trị đã mã hóa
    @Column(name = "secret_key_merchant", length = 2048)
    private String secretKeyMerchant;

    @Column(name = "secret_key_webhooks", length = 2048)
    private String secretKeyWebhooks;




    // Thời điểm tạo cấu hình
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Thời điểm cập nhật cấu hình gần nhất
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}