package com.test.spring.warehouseshop.service.impl;

import com.test.spring.warehouseshop.domain.Order;
import com.test.spring.warehouseshop.domain.OrderItem;
import com.test.spring.warehouseshop.domain.Stock;
import com.test.spring.warehouseshop.domain.Variant;
import com.test.spring.warehouseshop.model.request.OrderItemRequest;
import com.test.spring.warehouseshop.repository.OrderRepository;
import com.test.spring.warehouseshop.repository.StockRepository;
import com.test.spring.warehouseshop.repository.VariantRepository;
import com.test.spring.warehouseshop.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final VariantRepository variantRepository;
    private final StockRepository stockRepository;

    @Override
    @Transactional
    public Order create(List<OrderItemRequest> items) {

        log.info("Create order with {} items", items.size());

        if (items == null || items.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Order items cannot be empty");
        }

        Order order = new Order();
        order.setStatus("CREATED");

        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderItemRequest req : items) {

            log.info("Loop variant {}, qty: {}", req.getVariantId(), req.getQty());

            // Validate variant exists
            Variant variant = variantRepository.findById(req.getVariantId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Variant not found: " + req.getVariantId()
                    ));

            // Validate stock exists
            Stock stock = stockRepository.findForUpdate(req.getVariantId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Stock not found for variant: " + req.getVariantId()
                    ));

            // Check stock availability
            long available = stock.getQty() - stock.getReservedQty();
            if (available < req.getQty()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Out of stock for variant " + req.getVariantId() +
                                ". Available: " + available
                );
            }

            // Update stock
            // stock.setQty(stock.getQty() - req.getQty());
            stock.setReservedQty(stock.getReservedQty() + req.getQty());
            stockRepository.save(stock);

            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setVariant(variant);
            oi.setVariantId(variant.getId());
            oi.setQty(req.getQty());
            oi.setPrice(variant.getPrice());

            orderItems.add(oi);

            BigDecimal totalOrders = variant.getPrice()
                    .multiply(BigDecimal.valueOf(req.getQty()));
            order.setTotal(order.getTotal().add(totalOrders));
        }

        order.setItems(orderItems);

        Order saved = orderRepository.save(order);
        log.info("Order created id: {}", saved.getId());
        return saved;
    }

    @Override
    @Transactional
    public void cancel(Long orderId) {
        Order order = get(orderId);

        if ("CANCELLED".equals(order.getStatus())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Order already cancelled");
        }

        // Return reserved stock
        for (OrderItem item : order.getItems()) {
            Stock stock = stockRepository.findForUpdate(item.getVariantId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Stock not found for variant: " + item.getVariantId()
                    ));

            stock.setReservedQty(stock.getReservedQty() - item.getQty());
            stockRepository.save(stock);
        }

        // Update status
        order.setStatus("CANCELLED");
        log.info("Order cancelled id: {}", order.getId());
        orderRepository.save(order);
    }

    @Override
    public Order get(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Order not found: " + orderId
                ));
    }


    @Override
    public List<Order> findAll() {
        return orderRepository.findAll();
    }


}


