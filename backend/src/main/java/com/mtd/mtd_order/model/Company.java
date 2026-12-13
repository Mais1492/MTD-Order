package com.mtd.mtd_order.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.List;

@Entity
public class Company implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    //  unique
    @Column(unique = true, nullable = false)
    private String name;

    /**
     * Short, unique company code used as the prefix of commission numbers,
     * e.g. "TS" produces TS-0001, TS-0002, ...
     */
    @Column(unique = true, nullable = false, length = 10)
    private String shorthand;

    /**
     * The last order sequence issued for this company.  The value is advanced
     * under a database lock when an order is created.
     */
    @Column(nullable = false, columnDefinition = "BIGINT DEFAULT 0")
    private long commissionSequence;

    @OneToMany(mappedBy = "company")
    private List<MtdUser> users;

    @OneToMany(mappedBy = "company")
    private List<MtdOrder> orders;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShorthand() {
        return shorthand;
    }

    public void setShorthand(String shorthand) {
        this.shorthand = shorthand == null ? null : shorthand.trim().toUpperCase();
    }

    public long getCommissionSequence() {
        return commissionSequence;
    }

    public void setCommissionSequence(long commissionSequence) {
        this.commissionSequence = commissionSequence;
    }

    public List<MtdUser> getUsers() {
        return users;
    }

    public void setUsers(List<MtdUser> users) {
        this.users = users;
    }

    public List<MtdOrder> getOrders() {
        return orders;
    }

    public void setOrders(List<MtdOrder> orders) {
        this.orders = orders;
    }
}
