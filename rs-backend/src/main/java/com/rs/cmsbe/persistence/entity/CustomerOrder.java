package com.rs.cmsbe.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class CustomerOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;

    private OffsetDateTime createdAt;

    private Boolean finished;

    private String customerEmail;

    private String customerPhoneNumber;

    private String deliveryAddress;

    private Integer totalPriceEurCents;

    private String specialInstructions;

    @OneToMany(mappedBy = "customerOrder", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems;

}