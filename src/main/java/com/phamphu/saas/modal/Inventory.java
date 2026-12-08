package com.phamphu.saas.modal;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventories")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Integer quantity;

    @ManyToOne(fetch = FetchType.LAZY)
    private Product product;


    @ManyToOne(fetch = FetchType.LAZY)
    private Branch branch;

    @Column(name = "reserved_quantity", columnDefinition = "0", nullable = true)
    private Integer reservedQuantity;

    @Column(name = "last_updated")
    @UpdateTimestamp
    private LocalDateTime lastUpdated;


}
