package com.test.spring.warehouseshop.controller;

import com.test.spring.warehouseshop.model.request.OrderRequest;
import com.test.spring.warehouseshop.model.response.OrderResponse;
import com.test.spring.warehouseshop.model.response.WebResponse;
import com.test.spring.warehouseshop.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @Operation(summary = "Create a new order")
    @PostMapping(
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<OrderResponse> createOrder(@RequestBody @Valid OrderRequest request) {
        return WebResponse.<OrderResponse>builder()
                .data(OrderResponse.from(orderService.create(request.getItems())))
                .build();
    }

    @Operation(summary = "Find all orders")
    @GetMapping(
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<List<OrderResponse>> findAll() {
        return WebResponse.<List<OrderResponse>>builder()
                .data(orderService.findAll().stream()
                        .map(OrderResponse::from)
                        .toList())
                .build();
    }

    @Operation(summary = "Get order by ID")
    @GetMapping(
            path = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<OrderResponse> get(@PathVariable Long id) {
        return WebResponse.<OrderResponse>builder()
                .data(OrderResponse.from(orderService.get(id)))
                .build();
    }

    @Operation(summary = "Cancel order")
    @DeleteMapping(
            path = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<String> cancel(@PathVariable Long id) {
        orderService.cancel(id);
        return WebResponse.<String>builder().data("OK").build();
    }

}

