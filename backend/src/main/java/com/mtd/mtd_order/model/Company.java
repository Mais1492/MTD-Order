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
    private String companyName;

    @OneToMany(mappedBy = "company")
    private List<MtdOrder> users;

    @OneToMany(mappedBy = "company")
    private List<MtdOrder> orders;
}