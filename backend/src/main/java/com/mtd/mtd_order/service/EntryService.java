package com.mtd.mtd_order.service;

import com.mtd.mtd_order.model.Product;

import java.util.List;


/**
 * Service interface for managing Entry entities.
 *
 * This interface defines the basic CRUD operations for user management.
 */
public interface EntryService {

    Product create(Product product);

    Product get(Long id);

    List<Product> getAllByOrderId(Long orderId);


}