package com.mtd.mtd_order.dto.mtdOrder;

import com.mtd.mtd_order.dto.detail.DetailDTO;
import com.mtd.mtd_order.dto.product.ProductDTO;
import com.mtd.mtd_order.model.Product;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * A DTO representing information about an order and it's products.
 */
public record OrderDetailDTO(OrderDTO order,
                             List<ProductDTO> products,
                             List<DetailDTO> details) {
}