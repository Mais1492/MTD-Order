package com.mtd.mtd_order.dto.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/** Product data supplied while creating an order. */
public record ProductCreateDTO(@NotBlank String name,
                               @NotBlank String articleNumber,
                               @NotBlank String color,
                               @NotBlank String size,
                               @NotNull @Positive Integer amount) {
}
