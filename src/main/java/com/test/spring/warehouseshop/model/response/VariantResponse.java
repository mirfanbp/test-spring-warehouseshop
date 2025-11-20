package com.test.spring.warehouseshop.model.response;

import com.test.spring.warehouseshop.domain.Variant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VariantResponse {
    private Long id;
    private Long itemId;
    private String name;
    private String sku;
    private BigDecimal price;
    private Map<String, Object> attributes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static VariantResponse from(Variant variant) {
        VariantResponse response = new VariantResponse();
        response.setId(variant.getId());
        response.setItemId(variant.getItem().getId());
        response.setName(variant.getName());
        response.setSku(variant.getSku());
        response.setPrice(variant.getPrice());
        response.setAttributes(variant.getAttributes());
        response.setCreatedAt(variant.getCreatedAt());
        response.setUpdatedAt(variant.getUpdatedAt());
        return response;
    }
}

