package com.test.spring.warehouseshop.service.impl;

import com.test.spring.warehouseshop.domain.Item;
import com.test.spring.warehouseshop.repository.ItemRepository;
import com.test.spring.warehouseshop.service.ItemService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor // modern than Autowired
@Slf4j
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    @Override
    @Transactional
    public Item create(String name, String description, Map<String, Object> attributesDefinition) {
        log.info("Create item name: {}", name);

        Item item = new Item();
        item.setName(name);
        item.setDescription(description);
        item.setAttributesDefinition(attributesDefinition);

        return itemRepository.save(item);
    }

    @Override
    @Transactional
    public Item update(Long id, String name, String description, Map<String, Object> attributesDefinition) {
        log.info("Update item id: {}", id);

        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Item not found: " + id));

        item.setName(name);
        item.setDescription(description);
        item.setAttributesDefinition(attributesDefinition);

        return itemRepository.save(item);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        log.info("Delete item id: {}", id);

        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Item not found: " + id));

        itemRepository.delete(item);
    }

    @Override
    public Item get(Long id) {
        log.info("Get item id: {}", id);

        return itemRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Item not found: " + id));
    }

    @Override
    public List<Item> findAll() {
        log.info("Find all items");
        return itemRepository.findAll();
    }
}


