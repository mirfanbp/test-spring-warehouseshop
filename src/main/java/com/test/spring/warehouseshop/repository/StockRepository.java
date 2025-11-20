package com.test.spring.warehouseshop.repository;

import com.test.spring.warehouseshop.domain.Stock;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {

    Optional<Stock> findByVariantId(Long variantId);

    // handle to transaction get stock in the same time (concurrency)
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM Stock s WHERE s.variant.id = :variantId")
    Optional<Stock> findForUpdate(Long variantId);

}
