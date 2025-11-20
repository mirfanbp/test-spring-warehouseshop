package com.test.spring.warehouseshop.service;

import com.test.spring.warehouseshop.domain.Order;
import com.test.spring.warehouseshop.model.request.OrderItemRequest;

import java.util.List;

public interface OrderService {
    Order create(List<OrderItemRequest> items);
    void cancel(Long id);
    Order get(Long id);
    List<Order> findAll();

}

