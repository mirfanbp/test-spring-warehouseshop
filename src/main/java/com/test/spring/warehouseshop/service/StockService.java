package com.test.spring.warehouseshop.service;

import com.test.spring.warehouseshop.domain.Stock;

public interface StockService {
    Stock increase(Long variantId, Long qty);
    Stock update(Long variantId, Long qty);
    Stock get(Long variantId);
}

