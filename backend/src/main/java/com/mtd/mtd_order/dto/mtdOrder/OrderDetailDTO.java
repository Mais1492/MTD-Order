package com.mtd.mtd_order.dto.mtdOrder;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * A DTO representing detailed information about an order.
 */
public record OrderDetailDTO(Long id,
                             String status,
                             String commission,
                             Integer commissionNumber,
                             LocalDateTime creationDate,
                             LocalDate deliveryDate,
                             Boolean isStrictDeliveryDate,
                             String companyName) {
}