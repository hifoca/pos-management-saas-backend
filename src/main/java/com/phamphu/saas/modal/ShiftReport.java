package com.phamphu.saas.modal;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "shift_report")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ShiftReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "shift_start")
    private LocalDateTime shiftStart;

    @Column(name = "shift_end")
    private LocalDateTime shiftEnd;

    @ManyToOne
    @JoinColumn(name = "cashier_id")
    private User cashier;


    @ManyToOne
    private Branch branch;


    @Column(name = "total_sales")
    private Double totalSales;


    @Column(name = "total_refunds")
    private Double totalRefunds;

    @Column(name = "net_sales")
    private Double netSales;

    @Column(name = "total_orders")
    private int totalOrders;



}
