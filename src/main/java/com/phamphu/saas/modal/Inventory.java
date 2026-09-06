package com.phamphu.saas.modal;

import jakarta.persistence.*;
import lombok.*;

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

    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;


}
