package com.mtd.mtd_order.model;

import com.mtd.mtd_order.enums.OrderStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class MtdOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private String commission;

    // wird automatisch vergeben -> companyNumber + fortlaufend
    private Integer commissionNumber;

    // Erstellungsdatum
    private LocalDateTime creationDate;

    // gewünscht - optional
    private LocalDateTime deliveryDate;

    @OneToMany(mappedBy = "order")
    private List<Product> products;

    @OneToMany(mappedBy = "order")
    private List<Detail> details;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;
}