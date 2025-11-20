package com.test.spring.warehouseshop.repository;

import com.test.spring.warehouseshop.domain.Variant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface VariantRepository extends JpaRepository<Variant, Long> {

    List<Variant> findAllByItemId(Long itemId);

    boolean existsByItemIdAndAttributes(Long itemId, Map<String, Object> attributes);
}
