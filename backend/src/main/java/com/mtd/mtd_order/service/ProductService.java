package com.mtd.mtd_order.service;

import com.mtd.mtd_order.model.MtdOrder;
import com.mtd.mtd_order.model.Product;

import java.util.List;


/**
 * Service interface for managing Order entities.
 *
 * This interface defines the basic CRUD operations for user management.
 */
public interface ProductService {

    Product create(Product order);

    Product get(Long id);

    List<Product> getAll();

    List<Product> getAllByOrderId(Long orderId);
}