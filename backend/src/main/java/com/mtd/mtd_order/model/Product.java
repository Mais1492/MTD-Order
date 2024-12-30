package com.mtd.mtd_order.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    private String articleNumber;

    private String color;

    private String size;

    private Integer amount;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private MtdOrder order;
}
