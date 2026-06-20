package com.phamphu.saas.modal;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "subscription_plan")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SubscriptionPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // e.g., Starter, Pro

    private String description;

    @Column(nullable = false)
    private Double price;



    @Column(nullable = false, name = "max_branches")
    private Integer maxBranches;

    @Column(nullable = false, name = "max_users")
    private Integer maxUsers; // Max cashier/staff accounts

    @Column(nullable = false, name = "max_products")
    private Integer maxProducts;

    @Column(name = "enable_advanced_reports")
    private Boolean enableAdvancedReports;   //Access detail report

    @Column(name = "enable_invoice_branding")
    private Boolean enableInvoiceBranding;   // Customize invoice template

    @Column(name = "enable_inventory")
    private Boolean enableInventory;         // Enable inventory system


    @Column(name = "enable_ecommerce")
    private Boolean enableEcommerce;


    @Column(name = "enable_integrations")
    private Boolean enableIntegrations;





    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;



}
