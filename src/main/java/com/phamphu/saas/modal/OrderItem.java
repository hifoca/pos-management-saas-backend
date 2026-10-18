package com.phamphu.saas.modal;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "order_item")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer quantity;

    // giá bán tại thời điểm đặt hàng, không đọc lại từ product vì giá có thể thay đổi sau này
    @Column(name = "price", precision = 19, scale = 0, nullable = false)
    private BigDecimal price;

    @Column(name = "product_name", nullable = false, length = 255)
    private String productName;

    @Column(name = "product_sku", nullable = false, length = 100)
    private String productSku;

    @ManyToOne
    private Product product;

    @ManyToOne
    private Order order;

}
