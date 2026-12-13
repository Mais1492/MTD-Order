package com.mtd.mtd_order.dto.mtdOrder;

import com.mtd.mtd_order.dto.detail.DetailCreateDTO;
import com.mtd.mtd_order.dto.product.ProductCreateDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

/**
 * Request used to create an order. Server-owned values (status, company,
 * creation time, and commission number) are deliberately absent.
 */
public record OrderCreateDTO(@NotBlank String commission,
                             @NotBlank String origin,
                             @NotNull LocalDate deliveryDate,
                             boolean strictDeliveryDate,
                             @NotEmpty List<@Valid ProductCreateDTO> products,
                             List<@Valid DetailCreateDTO> details) {
}
