package com.mtd.mtd_order.dto.product;

/**
 * A DTO representing detailed information about a product.
 */
public record ProductDTO(Long id,
                         String name,
                         String articleNumber,
                         String color,
                         String size,
                         Integer amount) {
}