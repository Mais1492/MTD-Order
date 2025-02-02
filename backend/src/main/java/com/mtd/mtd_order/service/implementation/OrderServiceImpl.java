package com.mtd.mtd_order.service.implementation;


import com.mtd.mtd_order.exception.ResourceNotFoundException;
import com.mtd.mtd_order.model.MtdOrder;
import com.mtd.mtd_order.repository.OrderRepository;
import com.mtd.mtd_order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
    public List<MtdOrder> getAll() {
        return orderRepository.findAll();
    }

    @Override
    public List<MtdOrder> getAllByCompanyId(Long companyId) {
        return orderRepository.findAllByCompanyId(companyId);
    }

}
