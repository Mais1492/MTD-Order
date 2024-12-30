package com.mtd.mtd_order.service;

import com.mtd.mtd_order.dto.mtduser.UserDetailDTO;
import com.mtd.mtd_order.dto.mtduser.UserListDTO;
import com.mtd.mtd_order.model.MtdUser;
import org.springframework.data.domain.Page;

import java.util.List;


/**
 * Service interface for managing DocoUser entities.
 *
 * This interface defines the basic CRUD operations for user management.
 */
public interface UserService {

    MtdUser create(MtdUser user);

    MtdUser get(Long id);

    List<MtdUser> getAll();

    MtdUser update(MtdUser userDetails);

    void delete(Long id);

    UserDetailDTO getDetailDTO(Long id);

    Page<UserListDTO> getAllListDTOs(int page,
                                     int size,
                                     boolean active,
                                     String filter,
                                     String sort);
}