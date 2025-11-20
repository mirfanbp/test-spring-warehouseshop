package com.test.spring.warehouseshop.controller;

import com.test.spring.warehouseshop.domain.Stock;
import com.test.spring.warehouseshop.model.request.StockUpdateRequest;
import com.test.spring.warehouseshop.model.response.StockResponse;
import com.test.spring.warehouseshop.model.response.WebResponse;
import com.test.spring.warehouseshop.service.StockService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

   @Operation(summary = "Increase stock of a variant")
   @PostMapping("/{variantId}/increase")
    public WebResponse<StockResponse> increase(@PathVariable Long variantId, @RequestBody @Valid StockUpdateRequest request) {
        return WebResponse.<StockResponse>builder()
                .data(StockResponse.from(stockService.increase(variantId, request.getQty())))
                .build();
    }

    @Operation(summary = "Update stock quantity")
    @PutMapping("/{variantId}")
    public WebResponse<StockResponse> update(@PathVariable Long variantId, @RequestBody @Valid StockUpdateRequest request) {
        // for stock opname, adjustment stock
        return WebResponse.<StockResponse>builder()
                .data(StockResponse.from(stockService.update(variantId, request.getQty())))
                .build();
    }

    @Operation(summary = "Get stock of a variant")
    @GetMapping("/{variantId}")
    public WebResponse<StockResponse> get(@PathVariable Long variantId) {
        return WebResponse.<StockResponse>builder()
                .data(StockResponse.from(stockService.get(variantId)))
                .build();
    }
}

