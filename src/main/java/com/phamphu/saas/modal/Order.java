package com.phamphu.saas.modal;

import com.phamphu.saas.enums.OrderStatus;
import com.phamphu.saas.enums.PaymentType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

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
    private Double totalAmount;

    @ManyToOne
    private Branch branch;

    @ManyToOne
    private User cashier;

    @ManyToOne
    private Customer customer;


    @Column(name = "payment_type")
    private PaymentType paymentType;

    @Column(name = "order_status")
    private OrderStatus orderStatus;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
