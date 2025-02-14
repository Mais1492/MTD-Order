package com.mtd.mtd_order.dto.product;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * A DTO representing detailed information about a product.
 */
public record ProductDetailDTO(Long id,
                               String name,
                               String articleNumber,
                               String color,
                               String size,
                               Integer amount) {
}