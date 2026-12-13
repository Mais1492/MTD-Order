package com.mtd.mtd_order.model;

import jakarta.persistence.*;

@Entity
public class Detail {

    @Id
    @SequenceGenerator(name = "detailIdGenerator", sequenceName = "detail_seq", initialValue = 10000, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "detailIdGenerator")
    private Long id;

    // 1-8 & "Eigene Position"
    private String position;
    private String comment;
    // optional Druckfarbe
    private String color;

    @Lob
    private byte[] referenceImage;

    private String referenceImageFilename;

    private String referenceImageContentType;

    @Lob
    private byte[] proof;

    private String proofFilename;

    private String proofContentType;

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

    public byte[] getReferenceImage() {
        return referenceImage;
    }

    public void setReferenceImage(byte[] referenceImage) {
        this.referenceImage = referenceImage;
    }

    public byte[] getProof() {
        return proof;
    }

    public void setProof(byte[] proof) {
        this.proof = proof;
    }

    public String getReferenceImageFilename() {
        return referenceImageFilename;
    }

    public void setReferenceImageFilename(String referenceImageFilename) {
        this.referenceImageFilename = referenceImageFilename;
    }

    public String getReferenceImageContentType() {
        return referenceImageContentType;
    }

    public void setReferenceImageContentType(String referenceImageContentType) {
        this.referenceImageContentType = referenceImageContentType;
    }

    public String getProofFilename() {
        return proofFilename;
    }

    public void setProofFilename(String proofFilename) {
        this.proofFilename = proofFilename;
    }

    public String getProofContentType() {
        return proofContentType;
    }

    public void setProofContentType(String proofContentType) {
        this.proofContentType = proofContentType;
    }

    public MtdOrder getOrder() {
        return order;
    }

    public void setOrder(MtdOrder order) {
        this.order = order;
    }
}
