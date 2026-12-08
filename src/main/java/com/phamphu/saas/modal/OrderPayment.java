package com.phamphu.saas.modal;

import com.phamphu.saas.enums.PaymentGateway;
import com.phamphu.saas.enums.PaymentStatus;
import com.phamphu.saas.enums.PaymentType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
@Table(name = "order_payment")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class OrderPayment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Phương thức thanh toán: CASH, QR
    @Enumerated(EnumType.STRING)
    @Column(name = "payment_type", nullable = false)
    private PaymentType paymentType;

    @ManyToOne(fetch = FetchType.LAZY)
    private Order order;


    // Nội dung chuyển khoản dùng để nhận diện thanh toán
    @Column(name = "payment_content", unique = true)
    private String paymentContent;

    // Mã giao dịch do bên cung cấp thanh toán trả về
    @Column(name = "transaction_id", unique = true)
    private String transactionId;

    // Mã tham chiếu giao dịch
    @Column(name = "reference_code")
    private String referenceCode;

    // Thời điểm thanh toán thành công
    @Column(name = "paid_at")
    private LocalDateTime paidAt;

    // Trạng thái thanh toán
    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status")
    private PaymentStatus paymentStatus;


    // Số tiền cần thanh toán của giao dịch này (VND)
    @Column(name = "receivedAmount", nullable = false, precision = 19, scale = 0)
    private BigDecimal receivedAmount;

    // Lý do thanh toán thất bại
    @Column(name = "failure_reason", length = 1000)
    private String failureReason;

    // Thời điểm tạo giao dịch thanh toán

    @Column(name = "created_at", nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;
}
