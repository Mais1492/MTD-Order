package com.mtd.mtd_order.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mtd.mtd_order.enums.OrderStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class MtdOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    // TODO order can be deleted by user as long as status = OPEN
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private String commission;

    // wird automatisch vergeben -> companyNumber + fortlaufend
    private Integer commissionNumber;

    // Erstellungsdatum
    private LocalDateTime creationDate;

    // gewünscht - optional
    private LocalDateTime deliveryDate;

    private Boolean isStrictDeliveryDate;

    @OneToMany(mappedBy = "order")
    private List<Product> products;

    @OneToMany(mappedBy = "order")
    private List<Detail> details;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "company_id")
    private Company company;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public String getCommission() {
        return commission;
    }

    public void setCommission(String commission) {
        this.commission = commission;
    }

    public Integer getCommissionNumber() {
        return commissionNumber;
    }

    public void setCommissionNumber(Integer commissionNumber) {
        this.commissionNumber = commissionNumber;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public LocalDateTime getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDateTime deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public Boolean getStrictDeliveryDate() {
        return isStrictDeliveryDate;
    }

    public void setStrictDeliveryDate(Boolean strictDeliveryDate) {
        isStrictDeliveryDate = strictDeliveryDate;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public List<Detail> getDetails() {
        return details;
    }

    public void setDetails(List<Detail> details) {
        this.details = details;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}