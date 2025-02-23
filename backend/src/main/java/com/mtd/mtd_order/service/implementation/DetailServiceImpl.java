package com.mtd.mtd_order.service.implementation;

import com.mtd.mtd_order.exception.ResourceNotFoundException;
import com.mtd.mtd_order.model.Detail;
import com.mtd.mtd_order.repository.DetailRepository;
import com.mtd.mtd_order.service.DetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for managing Order entities.
 */
@Service
public class DetailServiceImpl implements DetailService {

    private final DetailRepository detailRepository;

    @Autowired
    public DetailServiceImpl(DetailRepository detailRepository) {
        this.detailRepository = detailRepository;
    }

    @Override
    public Detail create(Detail detail) {
        return detailRepository.save(detail);
    }

    @Override
    public Detail get(Long id) {
        return detailRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Detail not found with id " + id));
    }

    @Override
    public List<Detail> getAllByEntryId(Long orderId) {
        return detailRepository.findAllByOrderId(orderId);
    }

}
