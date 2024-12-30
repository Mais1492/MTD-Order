package com.mtd.mtd_order.dto.mtduser;

import java.util.List;

/**
 * A generic DTO holding pageable information.
 */
public record PagedResponseDTO<T>(List<T> content,
int currentPage,
long totalItems,
int totalPages) {
        }