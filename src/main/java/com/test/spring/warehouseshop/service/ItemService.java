package com.test.spring.warehouseshop.service;

import com.test.spring.warehouseshop.domain.Item;

import java.util.List;
import java.util.Map;

public interface ItemService {
    Item create(String name, String description, Map<String, Object> attributesDefinition);
    Item update(Long id, String name, String description, Map<String, Object> attributesDefinition);
    void delete(Long id);
    Item get(Long id);
    List<Item> findAll();
}


