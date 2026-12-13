package com.mtd.mtd_order.service.implementation;


import com.mtd.mtd_order.enums.OrderStatus;
import com.mtd.mtd_order.dto.mtdOrder.OrderCreateDTO;
import com.mtd.mtd_order.exception.ResourceNotFoundException;
import com.mtd.mtd_order.mapper.DetailMapper;
import com.mtd.mtd_order.mapper.ProductMapper;
import com.mtd.mtd_order.model.Company;
import com.mtd.mtd_order.model.Detail;
import com.mtd.mtd_order.model.MtdOrder;
import com.mtd.mtd_order.model.Product;
import com.mtd.mtd_order.repository.CompanyRepository;
import com.mtd.mtd_order.repository.OrderRepository;
import com.mtd.mtd_order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.io.IOException;
import java.util.Map;
import java.util.Collection;
import java.util.List;

/**
 * Service implementation for managing Order entities.
 */
@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CompanyRepository companyRepository;
    private final ProductMapper productMapper;
    private final DetailMapper detailMapper;

    @Autowired
    public OrderServiceImpl(OrderRepository orderRepository,
                            CompanyRepository companyRepository,
                            ProductMapper productMapper,
                            DetailMapper detailMapper) {
        this.orderRepository = orderRepository;
        this.companyRepository = companyRepository;
        this.productMapper = productMapper;
        this.detailMapper = detailMapper;
    }

    @Override
    @Transactional
    public MtdOrder create(OrderCreateDTO createDTO, Company company, Map<String, MultipartFile> files) {
        Company lockedCompany = companyRepository.findLockedById(company.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with id " + company.getId()));

        long nextSequence = lockedCompany.getCommissionSequence() + 1;
        lockedCompany.setCommissionSequence(nextSequence);

        MtdOrder order = new MtdOrder();
        order.setCommission(createDTO.commission().trim());
        order.setOrigin(createDTO.origin().trim());
        order.setCommissionNumber(formatCommissionNumber(lockedCompany, nextSequence));
        order.setCreationDate(LocalDateTime.now(ZoneOffset.UTC));
        order.setDeliveryDate(createDTO.deliveryDate());
        order.setStrictDeliveryDate(createDTO.strictDeliveryDate());
        order.setStatus(OrderStatus.OPEN);
        order.setCompany(lockedCompany);

        List<Product> products = createDTO.products().stream()
                .map(productMapper::toEntity)
                .peek(product -> product.setOrder(order))
                .toList();
        order.setProducts(products);

        List<Detail> details = new ArrayList<>();
        if (createDTO.details() != null) {
            for (int index = 0; index < createDTO.details().size(); index++) {
                Detail detail = detailMapper.toEntity(createDTO.details().get(index));
                detail.setOrder(order);
                attachFile(detail, files.get("referenceImage-" + index), true);
                attachFile(detail, files.get("proof-" + index), false);
                details.add(detail);
            }
        }
        order.setDetails(details);

        return orderRepository.save(order);
    }

    /** Builds a commission number like TS-0001 from the company's shorthand and its running sequence. */
    private String formatCommissionNumber(Company company, long sequence) {
        String shorthand = company.getShorthand();
        if (shorthand == null || shorthand.isBlank()) {
            throw new IllegalStateException("Company " + company.getName() + " has no shorthand configured");
        }
        return "%s-%04d".formatted(shorthand, sequence);
    }

    private void attachFile(Detail detail, MultipartFile file, boolean referenceImage) {
        if (file == null || file.isEmpty()) {
            return;
        }
        try {
            if (referenceImage) {
                detail.setReferenceImage(file.getBytes());
                detail.setReferenceImageFilename(file.getOriginalFilename());
                detail.setReferenceImageContentType(file.getContentType());
            } else {
                detail.setProof(file.getBytes());
                detail.setProofFilename(file.getOriginalFilename());
                detail.setProofContentType(file.getContentType());
            }
        } catch (IOException ex) {
            throw new IllegalArgumentException("Unable to read uploaded file", ex);
        }
    }

    @Override
    public MtdOrder get(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id " + id));
    }

    @Override
    @Transactional
    public void delete(MtdOrder order) {
        if (order.getStatus() != OrderStatus.OPEN) {
            throw new IllegalStateException("Only open orders can be deleted");
        }
        orderRepository.delete(order);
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
