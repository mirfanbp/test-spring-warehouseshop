package com.test.spring.warehouseshop.controller;

import com.test.spring.warehouseshop.model.request.VariantRequest;
import com.test.spring.warehouseshop.model.response.VariantResponse;
import com.test.spring.warehouseshop.model.response.WebResponse;
import com.test.spring.warehouseshop.service.VariantService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/variants")
@RequiredArgsConstructor
public class VariantController {

    private final VariantService variantService;

    @Operation(summary = "Create variant for an item")
    @PostMapping(
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<VariantResponse> create(@RequestBody VariantRequest request) {
        return WebResponse.<VariantResponse>builder()
                .data(VariantResponse.from(variantService.create(request)))
                .build();
    }

    @Operation(summary = "Get variant by ID")
    @GetMapping(
            path = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<VariantResponse> get(@PathVariable Long id) {
        return WebResponse.<VariantResponse>builder()
                .data(VariantResponse.from(variantService.get(id)))
                .build();
    }

    @Operation(summary = "Update variant")
    @PutMapping(
            path = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<VariantResponse> update(@PathVariable Long id, @RequestBody VariantRequest request) {
        return WebResponse.<VariantResponse>builder()
                .data(VariantResponse.from(variantService.update(id, request)))
                .build();
    }

    @Operation(summary = "Find all variants")
    @GetMapping
    public WebResponse<List<VariantResponse>> findAll() {
        return WebResponse.<List<VariantResponse>>builder()
                .data(variantService.findAll().stream().map(VariantResponse::from).toList())
                .build();
    }

    @Operation(summary = "Find variants by item")
    @GetMapping(
            path = "/item/{itemId}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<List<VariantResponse>> listByItem(@PathVariable Long itemId) {
        return WebResponse.<List<VariantResponse>>builder()
                .data(variantService.findAllByItem(itemId).stream().map(VariantResponse::from).toList())
                .build();
    }

    @Operation(summary = "Delete variant")
    @DeleteMapping(
            path = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<String> delete(@PathVariable Long id) {
        variantService.delete(id);
        return WebResponse.<String>builder().data("OK").build();
    }
}

