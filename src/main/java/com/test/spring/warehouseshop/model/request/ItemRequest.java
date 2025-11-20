package com.test.spring.warehouseshop.model.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemRequest {
    @NotBlank(message = "Name cannot be null")
    private String name;

    private String description;

    @NotNull(message = "Attributes Definition cannot be null")
    @NotEmpty(message = "Attributes Definition cannot be empty")
    private Map<String, Object> attributesDefinition;

}

