package com.mtd.mtd_order.service.implementation;

import com.mtd.mtd_order.exception.ResourceNotFoundException;
import com.mtd.mtd_order.model.Product;
import com.mtd.mtd_order.repository.EntryRepository;
import com.mtd.mtd_order.service.EntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for managing Order entities.
 */
@Service
public class EntryServiceImpl implements EntryService {

    private final EntryRepository entryRepository;

    @Autowired
    public EntryServiceImpl(EntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }

    @Override
    public Product create(Product order) {
        return entryRepository.save(order);
    }

    @Override
    public Product get(Long id) {
        return entryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entry not found with id " + id));
    }

    @Override
    public List<Product> getAllByOrderId(Long orderId) {
        return entryRepository.findAllByOrderId(orderId);
    }

}