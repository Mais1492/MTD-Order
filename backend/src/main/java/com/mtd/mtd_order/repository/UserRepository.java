package com.mtd.mtd_order.repository;

import com.mtd.mtd_order.dto.mtduser.UserDetailDTO;
import com.mtd.mtd_order.dto.mtduser.UserListDTO;
import com.mtd.mtd_order.model.MtdUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


/**
 * Repository interface for managing MtdUser entities.
 */
@Repository
public interface UserRepository extends JpaRepository<MtdUser, Long> {

    @Query("SELECT new com.mtd.mtd_order.dto.mtduser.UserDetailDTO"
            + "(u.id, u.userName, u.password) "
            + "FROM MtdUser u "
            + "WHERE u.id = :id")
    UserDetailDTO findDetailById(@Param("id") Long id);

    @Query("SELECT new com.mtd.mtd_order.dto.mtduser.UserListDTO"
            + "(u.id, u.userName, u.password) "
            + "FROM MtdUser u "
            + "WHERE :filter IS NULL "
            + "OR u.userName LIKE %:filter%")
    Page<UserListDTO> findAllUserList(@Param("filter") String filter,
                                      Pageable pageable);
}
