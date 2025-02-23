package com.mtd.mtd_order.repository;

import com.mtd.mtd_order.enums.OrderStatus;
import com.mtd.mtd_order.model.MtdOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


/**
 * Repository interface for managing MtdOrder entities.
 */
@Repository
public interface OrderRepository extends JpaRepository<MtdOrder, Long> {

    Optional<MtdOrder> findById(@Param("id") Long id);

    List<MtdOrder> findAllByStatus(@Param("status") OrderStatus status);

    List<MtdOrder> findAllByCompanyIdAndStatus(@Param("companyId") Long companyId,
                                               @Param("status") OrderStatus status);
}
