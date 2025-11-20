package com.test.spring.warehouseshop.service.impl;

import com.test.spring.warehouseshop.domain.Stock;
import com.test.spring.warehouseshop.domain.Variant;
import com.test.spring.warehouseshop.repository.StockRepository;
import com.test.spring.warehouseshop.repository.VariantRepository;
import com.test.spring.warehouseshop.service.StockService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
@Slf4j
public class StockServiceImpl implements StockService {

    private final StockRepository stockRepository;
    private final VariantRepository variantRepository;

    @Override
    @Transactional
    public Stock increase(Long variantId, Long qty) {
        log.info("Increase stock variantId: {}, qty: {}", variantId, qty);

        if (qty == null || qty <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Increase quantity must be > 0");
        }

        Variant variant = variantRepository.findById(variantId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Variant not found: " + variantId));

        Stock stock = stockRepository.findByVariantId(variantId)
                .orElseGet(() -> {
                    Stock s = new Stock();
                    s.setVariant(variant);
                    s.setVariantId(variantId);
                    s.setQty(0L);
                    s.setReservedQty(0L);
                    return stockRepository.save(s);
                });

        stock.setQty(stock.getQty() + qty);

        return stockRepository.save(stock);
    }

    @Override
    @Transactional
    public Stock update(Long variantId, Long newQty) {
        log.info("Update stock variantId: {}, newQty: {}", variantId, newQty);

        if (newQty == null || newQty < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "New quantity cannot be negative");
        }

        Stock stock = stockRepository.findByVariantId(variantId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Stock not found for variant: " + variantId));

        // Validate qty
        if (newQty < stock.getReservedQty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "New quantity is lower than reserved quantity");
        }

        stock.setQty(newQty);

        return stockRepository.save(stock);
    }

    @Override
    public Stock get(Long variantId) {
        log.info("Get stock variantId: {}", variantId);

        return stockRepository.findByVariantId(variantId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Stock not found for variant: " + variantId));
    }
}

