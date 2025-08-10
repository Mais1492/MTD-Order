package com.mtd.mtd_order.service.implementation;


import com.mtd.mtd_order.enums.OrderStatus;
import com.mtd.mtd_order.exception.ResourceNotFoundException;
import com.mtd.mtd_order.model.MtdOrder;
import com.mtd.mtd_order.repository.OrderRepository;
import com.mtd.mtd_order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

/**
 * Service implementation for managing Order entities.
 */
@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    @Autowired
    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public MtdOrder create(MtdOrder order) {
        return orderRepository.save(order);
    }

    @Override
    public MtdOrder get(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id " + id));
    }

    @Override
    public List<MtdOrder> getAllByStatus(Collection<OrderStatus> status) {
        if (status == null) {
            return orderRepository.findAll();
        } else {
            return orderRepository.findAllByStatusIn(status);
        }
    }

    @Override
    public List<MtdOrder> getAllByCompanyIdAndStatus(Long companyId, Collection<OrderStatus> status) {
        if (status == null) {
            return orderRepository.findAllByCompanyId(companyId);
        } else {
            return orderRepository.findAllByCompanyIdAndStatusIn(companyId, status);
        }
    }

}
