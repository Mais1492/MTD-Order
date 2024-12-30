package com.mtd.mtd_order.service;

import com.mtd.mtd_order.model.Detail;

import java.util.List;


/**
 * Service interface for managing Detail entities.
 *
 * This interface defines the basic CRUD operations for user management.
 */
public interface DetailService {

    Detail create(Detail detail);

    Detail get(Long id);

    List<Detail> getAllByEntryId(Long entryId);


}