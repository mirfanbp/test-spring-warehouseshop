package com.test.spring.warehouseshop.model.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemRequest {

    @NotNull
    private Long variantId;

    @NotNull(message = "Quantity cannot be null")
    @Min(value = 0, message = "Quantity must be >= 0")
    private Long qty;
}

