package com.test.spring.warehouseshop.model.response;

import com.test.spring.warehouseshop.domain.Stock;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StockResponse {
    private Long variantId;
    private Long qty;
    private Long reservedQty;

    public static StockResponse from(Stock s) {
        return StockResponse.builder()
                .variantId(s.getVariantId())
                .qty(s.getQty())
                .reservedQty(s.getReservedQty())
                .build();
    }
}

