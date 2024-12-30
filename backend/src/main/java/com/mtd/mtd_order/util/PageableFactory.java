package com.mtd.mtd_order.util;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.ArrayList;
import java.util.List;

/**
 * Factory that creates Pageable objects.
 */
public class PageableFactory {

    /**
     * Creates a Pageable object from given values.
     *
     * @param page page number
     * @param size page size
     * @param sort sort condition
     *
     * @return created Pageable object.
     */
    public static Pageable create(int page, int size, String sort) {
        List<Sort.Order> orders = new ArrayList<>();
        if (sort.contains(",")) {
            String[] sortParams = sort.split(",");
            for (int i = 0; i < sortParams.length; i += 2) {
                String property = sortParams[i];
                String direction = sortParams[i + 1];
                orders.add(new Sort.Order(Sort.Direction.fromString(direction), property));
            }
        } else {
            orders.add(new Sort.Order(Sort.Direction.ASC, sort));
        }

        return PageRequest.of(page, size, Sort.by(orders));
    }
}