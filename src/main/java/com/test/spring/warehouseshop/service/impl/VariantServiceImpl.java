package com.test.spring.warehouseshop.service.impl;

import com.test.spring.warehouseshop.domain.Item;
import com.test.spring.warehouseshop.domain.Variant;
import com.test.spring.warehouseshop.model.request.VariantRequest;
import com.test.spring.warehouseshop.repository.ItemRepository;
import com.test.spring.warehouseshop.repository.VariantRepository;
import com.test.spring.warehouseshop.service.VariantService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class VariantServiceImpl implements VariantService {

    private final VariantRepository variantRepository;
    private final ItemRepository itemRepository;

    @Override
    @Transactional
    public Variant create(VariantRequest request) {
        log.info("Create variant sku: {}, for itemId: {}", request.getSku(), request.getItemId());

        Item item = itemRepository.findById(request.getItemId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Item not found: " + request.getItemId()));

        Map<String, Object> definitions = item.getAttributesDefinition();
        Map<String, Object> attributes = request.getAttributes();

        validateAttributes(definitions, attributes);

        if (variantRepository.existsByItemIdAndAttributes(item.getId(), attributes)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Variant with same attribute combination already exists");
        }

        Variant variant = new Variant();
        variant.setItem(item);
        variant.setName(request.getName());
        variant.setSku(request.getSku());
        variant.setPrice(request.getPrice());
        variant.setAttributes(request.getAttributes());

        return variantRepository.save(variant);
    }

    @Override
    @Transactional
    public Variant update(Long id, VariantRequest request) {
        log.info("Update variant id: {}", id);

        Variant variant = variantRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Variant not found: " + id));

        Item item = itemRepository.findById(request.getItemId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Item not found: " + request.getItemId()));

        Map<String, Object> definitions = item.getAttributesDefinition();
        Map<String, Object> attributes = request.getAttributes();

        validateAttributes(definitions, attributes);

        variant.setName(request.getName());
        variant.setItem(item);
        variant.setSku(request.getSku());
        variant.setPrice(request.getPrice());
        variant.setAttributes(request.getAttributes());

        return variantRepository.save(variant);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        log.info("Delete variant id: {}", id);

        Variant variant = variantRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Variant not found: " + id));

        variantRepository.delete(variant);
    }

    @Override
    public Variant get(Long id) {
        log.info("Get variant id: {}", id);

        return variantRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Variant not found: " + id));
    }

    @Override
    public List<Variant> findAll() {
        log.info("Find All variants for itemId");
        return variantRepository.findAll();
    }

    @Override
    public List<Variant> findAllByItem(Long itemId) {
        log.info("Find By Item for itemId: {}", itemId);
        List<Variant> variants = variantRepository.findAllByItemId(itemId);
        if (variants.isEmpty() || variants == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Variant not found: " + itemId);
        }
        return variants;
    }

    private void validateAttributes(Map<String, Object> definitions, Map<String, Object> attributes) {
        if (definitions == null || definitions.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Attributes definition cannot be empty");
        }

        if (attributes == null || attributes.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Variant attributes cannot be empty");
        }

        for (String key : attributes.keySet()) {
            if (!definitions.containsKey(key)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Unknown attribute: " + key);
            }

            Object allowed = definitions.get(key);
            String value = attributes.get(key).toString();

            if (!(allowed instanceof List<?> list)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Invalid definition type for attribute '" + key );
            }

            if (!list.contains(value)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Invalid value for attribute '" + key + "': " + value + ". Allowed values: " + list);
            }
        }
    }
}


