package com.mtd.mtd_order.dto.mtdOrder;

import com.mtd.mtd_order.dto.detail.DetailDTO;
import com.mtd.mtd_order.dto.product.ProductDTO;

import java.util.List;

/**
 * A DTO representing information about an order and it's products.
 */
public record OrderCreateDTO(OrderDTO order,
                             List<ProductDTO> products,
                             List<DetailDTO> details) {
}