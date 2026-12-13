package com.mtd.mtd_order.service;

import com.mtd.mtd_order.enums.OrderStatus;
import com.mtd.mtd_order.dto.mtdOrder.OrderCreateDTO;
import com.mtd.mtd_order.model.Company;
import com.mtd.mtd_order.model.MtdOrder;
import org.springframework.web.multipart.MultipartFile;

import java.util.Collection;
import java.util.List;


/**
 * Service interface for managing Order entities.
 *
 * This interface defines the basic CRUD operations for user management.
 */
public interface OrderService {

    MtdOrder create(OrderCreateDTO createDTO, Company company, java.util.Map<String, MultipartFile> files);

    MtdOrder get(Long id);

    void delete(MtdOrder order);

    List<MtdOrder> getAllByStatus(Collection<OrderStatus> status);

    List<MtdOrder> getAllByCompanyIdAndStatus(Long companyId, Collection<OrderStatus> status);

}
