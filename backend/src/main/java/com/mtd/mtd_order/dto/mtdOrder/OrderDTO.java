package com.mtd.mtd_order.dto.mtdOrder;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * A DTO representing information about an order.
 */
public record OrderDTO(Long id,
                       String status,
                       String commission,
                       Integer commissionNumber,
                       // TODO split into list and detail
                       LocalDateTime creationDate,
                       LocalDate deliveryDate,
                       Boolean strictDeliveryDate,
                       String companyName) {
}