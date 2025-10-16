package com.example.boxmanagement.service;

import com.example.boxmanagement.enums.BoxState;
import com.example.boxmanagement.model.Box;
import com.example.boxmanagement.model.Item;
import com.example.boxmanagement.dto.ItemResponse;
import com.example.boxmanagement.repository.BoxRepository;
import com.example.boxmanagement.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class ItemService {

    private final ItemRepository itemRepository;
    private final BoxRepository boxRepository;

    private static final Pattern NAME_PATTERN = Pattern.compile("^[A-Za-z0-9_-]+$");
    private static final Pattern CODE_PATTERN = Pattern.compile("^[A-Z0-9_]+$");

    public ItemService(ItemRepository itemRepository, BoxRepository boxRepository) {
        this.itemRepository = itemRepository;
        this.boxRepository = boxRepository;
    }

    public Item loadItemIntoBox(Long boxId, Item item) throws Exception {
        Box box = boxRepository.findById(boxId)
                .orElseThrow(() -> new Exception("Box not found"));

        if (!NAME_PATTERN.matcher(item.getName()).matches()) {
            throw new Exception("Invalid item name. Only letters, numbers, hyphen and underscore allowed.");
        }

        if (!CODE_PATTERN.matcher(item.getCode()).matches()) {
            throw new Exception("Invalid item code. Only uppercase letters, numbers, and underscores allowed.");
        }

        if (box.getBatteryCapacity() < 25 && box.getState() == BoxState.LOADING) {
            throw new Exception("Cannot load box. Battery level is below 25%.");
        }

        double totalWeight = box.getItems().stream()
                .mapToDouble(Item::getWeight)
                .sum();

        if (totalWeight + item.getWeight() > box.getWeightLimit()) {
            throw new Exception("Box weight limit exceeded.");
        }

        item.setBox(box);
        Item savedItem = itemRepository.save(item);

        box.setState(BoxState.LOADING);
        boxRepository.save(box);

        return savedItem;
    }

    public List<ItemResponse> getAllItems() {
        return itemRepository.findAll()
                .stream()
                .map(this::mapToItemResponse)
                .collect(Collectors.toList());
    }

    public List<ItemResponse> getItemsByBoxId(Long boxId) {
        return itemRepository.findByBoxId(boxId)
                .stream()
                .map(this::mapToItemResponse)
                .collect(Collectors.toList());
    }

    public ItemResponse getItemById(Long id) throws Exception {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new Exception("Item not found"));
        return mapToItemResponse(item);
    }

    public Item createItem(Item item) throws Exception {
        if (!NAME_PATTERN.matcher(item.getName()).matches()) {
            throw new Exception("Invalid item name. Only letters, numbers, hyphen and underscore allowed.");
        }
        if (!CODE_PATTERN.matcher(item.getCode()).matches()) {
            throw new Exception("Invalid item code. Only uppercase letters, numbers, and underscores allowed.");
        }
        return itemRepository.save(item);
    }

    private ItemResponse mapToItemResponse(Item item) {
        ItemResponse response = new ItemResponse();
        response.setId(item.getId());
        response.setName(item.getName());
        response.setWeight(item.getWeight());
        response.setCode(item.getCode());
        if (item.getBox() != null) {
            response.setBoxId(item.getBox().getId());
            response.setBoxTxref(item.getBox().getTxref());
        }
        return response;
    }
}
