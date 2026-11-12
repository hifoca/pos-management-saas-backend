package com.phamphu.saas.modal;

import com.phamphu.saas.enums.OrderStatus;
import com.phamphu.saas.enums.PaymentGateway;
import com.phamphu.saas.enums.PaymentType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.math.BigDecimal;

@Entity
@Table(name = "orders")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "total_amount")

    private BigDecimal totalAmount;

    // số điểm khách đã dùng
    private Integer pointsUsed;

    // số tiền được giảm
    @Column(name = "discount_amount")
    private Double discountAmount;

    // tổng tiền hàng trước giảm
    @Column(name = "subtotal_amount", precision = 19, scale = 0)
    private Double subtotalAmount;

    @Column(name = "invoice_number", nullable = false, unique = true, length = 50)
    private String invoiceNumber;

    @ManyToOne
    private Branch branch;

    @ManyToOne
    private Store store;

    @ManyToOne
    private User cashier;

    @ManyToOne
    private Customer customer;

    @Column(name = "order_status")
    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
