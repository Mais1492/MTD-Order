package com.mtd.mtd_order.repository;

import com.mtd.mtd_order.model.MtdUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


/**
 * Repository interface for managing MtdUser entities.
 */
@Repository
public interface UserRepository extends JpaRepository<MtdUser, Long> {

    Optional<MtdUser> findByUsername(String username);
}
