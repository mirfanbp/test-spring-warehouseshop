package com.test.spring.warehouseshop.model.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VariantRequest {

    @NotNull(message = "Item Id cannot be null")
    private Long itemId;

    @NotBlank(message = "Name cannot be null")
    private String name;

    @NotBlank(message = "SKU cannot be null")
    private String sku;

    @NotNull(message = "Price cannot be null")
    private BigDecimal price;

    @NotNull(message = "Attributes cannot be null")
    @NotEmpty(message = "Attributes cannot be empty")
    private Map<String, Object> attributes;
}

