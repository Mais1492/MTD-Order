package com.mtd.mtd_order.dto.detail;

import com.mtd.mtd_order.dto.mtdOrder.OrderDTO;
import com.mtd.mtd_order.dto.product.ProductDTO;

import java.util.List;

/**
 * A DTO representing information about an order and it's products.
 */
public record DetailDTO(Long id,
                        String position,
                        String comment,
                        String color,
                        boolean hasReferenceImage,
                        String referenceImageFilename,
                        boolean hasProof,
                        String proofFilename) {
}
