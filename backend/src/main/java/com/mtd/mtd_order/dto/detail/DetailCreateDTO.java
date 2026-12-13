package com.mtd.mtd_order.dto.detail;

import jakarta.validation.constraints.NotBlank;

/** Print/detail data supplied while creating an order. */
public record DetailCreateDTO(@NotBlank String position,
                              String comment,
                              String color) {
}
