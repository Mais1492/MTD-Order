package com.mtd.mtd_order.model;

import jakarta.persistence.*;

@Entity
public class Detail {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    // 1-8 & "Eigene Position"
    private String position;
    private String comment;
    // optional Druckfarbe
    private String color;

    // list?
    @Lob
    private String referenceImage;

    // list?
    @Lob
    private String proof;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private MtdOrder order;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getReferenceImage() {
        return referenceImage;
    }

    public void setReferenceImage(String referenceImage) {
        this.referenceImage = referenceImage;
    }

    public String getProof() {
        return proof;
    }

    public void setProof(String proof) {
        this.proof = proof;
    }

    public MtdOrder getOrder() {
        return order;
    }

    public void setOrder(MtdOrder order) {
        this.order = order;
    }
}