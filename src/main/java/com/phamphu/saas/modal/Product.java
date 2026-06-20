package com.phamphu.saas.modal;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    //Mã định danh sp.
    @Column(unique = true, nullable = false)
    private String sku;


    //Gia goc
    @Column(nullable = false)
    private Double mrp;

    private String brand;


    @Column(nullable = false)
    private Double sellingPrice;

    private String image;

    @ManyToOne
    private Category category;

    @ManyToOne
    private Store store;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;



}
