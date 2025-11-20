package com.test.spring.warehouseshop.controller;

import com.test.spring.warehouseshop.model.request.ItemRequest;
import com.test.spring.warehouseshop.model.response.ItemResponse;
import com.test.spring.warehouseshop.model.response.WebResponse;
import com.test.spring.warehouseshop.service.ItemService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @Operation(
            summary = "Create a new item",
            description = "Name, description, and attribute definition"
    )
    @PostMapping(
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<ItemResponse> create(@RequestBody @Valid ItemRequest request) {
        return WebResponse.<ItemResponse>builder()
                .data(ItemResponse.from(
                        itemService.create(request.getName(), request.getDescription(), request.getAttributesDefinition())
                )).build();
    }

    @Operation(summary = "Find all items")
    @GetMapping
    public WebResponse<List<ItemResponse>> findAll() {
        return WebResponse.<List<ItemResponse>>builder()
                .data(itemService.findAll().stream().map(ItemResponse::from).toList())
                .build();
    }


    @Operation(summary = "Get item by ID")
    @GetMapping(
            path = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<ItemResponse> get(@PathVariable Long id) {
        return WebResponse.<ItemResponse>builder()
                .data(ItemResponse.from(itemService.get(id)))
                .build();
    }

    @Operation(summary = "Update an item by ID")
    @PutMapping(
            path = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<ItemResponse> update(@PathVariable Long id, @RequestBody @Valid ItemRequest request) {
        return WebResponse.<ItemResponse>builder()
                .data(ItemResponse.from(
                        itemService.update(id, request.getName(), request.getDescription(), request.getAttributesDefinition())
                )).build();
    }

    @Operation(summary = "Delete an item")
    @DeleteMapping(
            path = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<String> delete(@PathVariable Long id) {
        itemService.delete(id);
        return WebResponse.<String>builder().data("OK").build();
    }

}

