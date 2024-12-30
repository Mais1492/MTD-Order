package com.mtd.mtd_order.model;

import jakarta.persistence.*;

@Entity
public class Detail {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    // 1-21
    private Integer position;

    private String comment;

    // optional Druckfarbe
    private String color;

    // list?
    @Lob
    private Byte[] referenceImage;

    // list?
    @Lob
    private Byte[] proof;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private MtdOrder order;
}