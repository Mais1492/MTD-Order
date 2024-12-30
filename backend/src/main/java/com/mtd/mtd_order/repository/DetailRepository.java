package com.mtd.mtd_order.repository;

import com.mtd.mtd_order.model.Detail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


/**
 * Repository interface for managing Detail entities.
 */
@Repository
public interface DetailRepository extends JpaRepository<Detail, Long> {

    Optional<Detail> findById(@Param("id") Long id);

    List<Detail> findAllByOrderId(@Param("orderId") Long entryId);

}
