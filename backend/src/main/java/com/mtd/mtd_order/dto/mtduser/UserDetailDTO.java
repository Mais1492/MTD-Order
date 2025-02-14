package com.mtd.mtd_order.dto.mtduser;

/**
 * A DTO representing detailed information about a user.
 */
public record UserDetailDTO(Long id,
                            String username,
                            String password) {
}