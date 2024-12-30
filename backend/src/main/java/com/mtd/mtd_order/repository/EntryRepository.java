package com.mtd.mtd_order.repository;

import com.mtd.mtd_order.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


/**
 * Repository interface for managing MtdOrder entities.
 */
@Repository
public interface EntryRepository extends JpaRepository<Product, Long> {

    Optional<Product> findById(@Param("id") Long id);

    @Query("SELECT o.products "
            + "FROM MtdOrder o "
            + "WHERE o.id = :orderId")
    List<Product> findAllByOrderId(@Param("orderId") Long orderId);


}
