package com.mtd.mtd_order.service.implementation;


import com.mtd.mtd_order.exception.ResourceNotFoundException;
import com.mtd.mtd_order.model.Product;
import com.mtd.mtd_order.repository.ProductRepository;
import com.mtd.mtd_order.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for managing Order entities.
 */
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product create(Product order) {
        return productRepository.save(order);
    }


    @Override
    public Product get(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entry not found with id " + id));
    }

    @Override
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> getAllByOrderId(Long orderId) {
        return productRepository.findAllByOrderId(orderId);
    }
}
