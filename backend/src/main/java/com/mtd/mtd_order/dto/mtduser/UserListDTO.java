package com.mtd.mtd_order.dto.mtduser;

/**
 * A DTO representing a user in a list view.
 */
public record UserListDTO(Long id,
                          String userName,
                          String password) {
}