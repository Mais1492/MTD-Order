package com.mtd.mtd_order.dto;

/**
 * A DTO representing login information of a user.
 */
public record AuthRequest(String username,
                          String password) {
}