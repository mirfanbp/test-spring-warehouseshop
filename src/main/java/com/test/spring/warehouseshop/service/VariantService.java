package com.test.spring.warehouseshop.service;

import com.test.spring.warehouseshop.domain.Variant;
import com.test.spring.warehouseshop.model.request.VariantRequest;

import java.util.List;
import java.util.Map;

public interface VariantService {
    Variant create(VariantRequest request);
    Variant update(Long id, VariantRequest request);
    void delete(Long id);
    Variant get(Long id);

    List<Variant> findAll();
    List<Variant> findAllByItem(Long itemId);
}

