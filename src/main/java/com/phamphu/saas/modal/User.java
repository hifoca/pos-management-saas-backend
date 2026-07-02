package com.phamphu.saas.modal;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "password", length = 255)
    private String password;

    @Column(name = "phone", length = 255)
    private String phone;

    @Column(name = "email", nullable = false, unique = true)
    private String email;


    private Boolean verified;

    @ManyToOne(fetch = FetchType.LAZY)
    private Store store;

    @ManyToOne(fetch = FetchType.LAZY)
    private Branch branch;

    private LocalDateTime lastLogin;

    @CreationTimestamp
    private LocalDateTime createAt;

    @CreationTimestamp
    private LocalDateTime updateAt;

    @OneToMany(mappedBy = "user")
    private Set<UserRole> userRoles;











}
