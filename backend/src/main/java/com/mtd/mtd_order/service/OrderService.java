package com.mtd.mtd_order.service;

import com.mtd.mtd_order.enums.OrderStatus;
import com.mtd.mtd_order.model.MtdOrder;

import java.util.List;


/**
 * Service interface for managing Order entities.
 *
 * This interface defines the basic CRUD operations for user management.
 */
public interface OrderService {

    MtdOrder create(MtdOrder order);

    MtdOrder get(Long id);

    List<MtdOrder> getAllByStatus(OrderStatus status);

    List<MtdOrder> getAllByCompanyIdAndStatus(Long companyId, OrderStatus status);
}