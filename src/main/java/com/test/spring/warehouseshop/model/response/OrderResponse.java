package com.test.spring.warehouseshop.model.response;

import com.test.spring.warehouseshop.domain.Order;
import com.test.spring.warehouseshop.domain.OrderItem;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponse {

    private Long id;
    private String status;
    private List<OrderItemResponse> items;
    private LocalDateTime createdAt;

    public static OrderResponse from(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .items(order.getItems().stream()
                        .map(OrderResponse::toOrderItemResponse)
                        .toList())
                .build();
    }

    private static OrderItemResponse toOrderItemResponse(OrderItem oi) {
        return OrderItemResponse.builder()
                .variantId(oi.getVariantId())
                .qty(oi.getQty())
                .price(oi.getPrice())
                .build();
    }
}

