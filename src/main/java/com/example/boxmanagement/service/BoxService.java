package com.example.boxmanagement.service;

import com.example.boxmanagement.enums.BoxState;
import com.example.boxmanagement.exception.*;
import com.example.boxmanagement.model.Box;
import com.example.boxmanagement.model.Item;
import com.example.boxmanagement.dto.BoxResponse;
import com.example.boxmanagement.repository.BoxRepository;
import com.example.boxmanagement.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BoxService {

    private final BoxRepository boxRepository;
    private final ItemRepository itemRepository;

    public BoxService(BoxRepository boxRepository, ItemRepository itemRepository) {
        this.boxRepository = boxRepository;
        this.itemRepository = itemRepository;
    }

    public Box createBox(Box box) {
        box.setState(BoxState.IDLE);
        return boxRepository.save(box);
    }

    public List<Box> getAvailableBoxes() {
        return boxRepository.findByState(BoxState.IDLE);
    }

    public List<Item> getItems(Long boxId) {
        return itemRepository.findByBoxId(boxId);
    }

    public Box loadBox(Long boxId, List<Item> items) {
        Box box = boxRepository.findById(boxId)
                .orElseThrow(() -> new BoxNotFoundException("Box not found with ID: " + boxId));

        if (box.getState() != BoxState.IDLE) {
            throw new InvalidStateException("Box must be IDLE before loading");
        }

        double totalWeight = items.stream().mapToDouble(Item::getWeight).sum();

        if (totalWeight > box.getWeightLimit()) {
            throw new OverWeightException("Over weight limit: Total items weight (" + totalWeight
                    + "gr) exceeds box limit (" + box.getWeightLimit() + "gr)");
        }

        if (box.getBatteryCapacity() < 25) {
            throw new LowBatteryException("Battery too low for loading (must be >= 25%)");
        }

        box.setState(BoxState.LOADING);
        boxRepository.save(box);

        for (Item item : items) {
            item.setBox(box);
            itemRepository.save(item);
        }

        box.setState(BoxState.LOADED);
        return boxRepository.save(box);
    }

    public Box startDelivery(Long boxId) {
        Box box = boxRepository.findById(boxId)
                .orElseThrow(() -> new BoxNotFoundException("Box not found with ID: " + boxId));

        if (box.getState() != BoxState.LOADED) {
            throw new InvalidStateException("Box must be LOADED before delivery");
        }

        if (box.getBatteryCapacity() < 30) {
            throw new LowBatteryException("Battery too low for delivery (must be >= 30%)");
        }

        box.setState(BoxState.DELIVERING);
        return boxRepository.save(box);
    }

    public Box markDelivered(Long boxId) {
        Box box = boxRepository.findById(boxId)
                .orElseThrow(() -> new BoxNotFoundException("Box not found with ID: " + boxId));

        if (box.getState() != BoxState.DELIVERING) {
            throw new InvalidStateException("Box must be DELIVERING to mark as delivered");
        }

        box.setState(BoxState.DELIVERED);
        return boxRepository.save(box);
    }

    public Box startReturn(Long boxId) {
        Box box = boxRepository.findById(boxId)
                .orElseThrow(() -> new BoxNotFoundException("Box not found with ID: " + boxId));

        if (box.getState() != BoxState.DELIVERED) {
            throw new InvalidStateException("Box must be DELIVERED before returning");
        }

        box.setState(BoxState.RETURNING);
        return boxRepository.save(box);
    }

    public Box completeReturn(Long boxId) {
        Box box = boxRepository.findById(boxId)
                .orElseThrow(() -> new BoxNotFoundException("Box not found with ID: " + boxId));

        if (box.getState() != BoxState.RETURNING) {
            throw new InvalidStateException("Box must be RETURNING before marking idle");
        }

        box.setState(BoxState.IDLE);
        return boxRepository.save(box);
    }

    public int checkBattery(Long boxId) {
        Box box = boxRepository.findById(boxId)
                .orElseThrow(() -> new BoxNotFoundException("Box not found with ID: " + boxId));
        return box.getBatteryCapacity();
    }

    public List<BoxResponse> getAllBoxesStatus() {
        List<Box> boxes = boxRepository.findAll();

        return boxes.stream().map(box -> {
            double totalWeight = box.getItems().stream()
                    .mapToDouble(Item::getWeight)
                    .sum();

            boolean overWeight = totalWeight > box.getWeightLimit();
            boolean lowBattery = box.getBatteryCapacity() < 25;

            BoxResponse response = new BoxResponse();
            response.setId(box.getId());
            response.setTxref(box.getTxref());
            response.setWeightLimit(box.getWeightLimit());
            response.setBatteryCapacity(box.getBatteryCapacity());
            response.setState(box.getState().name());
            response.setOverWeight(overWeight);
            response.setLowBattery(lowBattery);

            return response;
        }).collect(Collectors.toList());
    }
}
