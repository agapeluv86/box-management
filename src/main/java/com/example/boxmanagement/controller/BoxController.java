package com.example.boxmanagement.controller;

import com.example.boxmanagement.dto.BoxRequest;
import com.example.boxmanagement.dto.BoxResponse;
import com.example.boxmanagement.dto.ItemRequest;
import com.example.boxmanagement.dto.ItemResponse;
import com.example.boxmanagement.model.Box;
import com.example.boxmanagement.model.Item;
import com.example.boxmanagement.service.BoxService;
import com.example.boxmanagement.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/boxes")
public class BoxController {

    private final BoxService boxService;
    private final ItemService itemService;

    public BoxController(BoxService boxService, ItemService itemService) {
        this.boxService = boxService;
        this.itemService = itemService;
    }

    @PostMapping
    public ResponseEntity<Box> createBox(@Valid @RequestBody BoxRequest request) {
        Box box = new Box();
        box.setTxref(request.getTxref());
        box.setWeightLimit(request.getWeightLimit());
        box.setBatteryCapacity(request.getBatteryCapacity());
        Box created = boxService.createBox(box);
        return ResponseEntity.ok(created);
    }

    @PostMapping("/{id}/load")
    public ResponseEntity<Box> loadBox(
            @PathVariable("id") Long id,
            @Valid @RequestBody List<ItemRequest> itemsRequest) throws Exception {

        List<Item> items = itemsRequest.stream().map(r -> {
            Item i = new Item();
            i.setName(r.getName());
            i.setWeight(r.getWeight());
            i.setCode(r.getCode());
            return i;
        }).collect(Collectors.toList());

        Box loaded = boxService.loadBox(id, items);
        return ResponseEntity.ok(loaded);
    }

    @GetMapping("/{id}/items")
    public ResponseEntity<List<Item>> getItems(@PathVariable("id") Long id) {
        List<Item> items = boxService.getItems(id);
        return ResponseEntity.ok(items);
    }

    @GetMapping("/available")
    public ResponseEntity<List<Box>> getAvailable() {
        List<Box> boxes = boxService.getAvailableBoxes();
        return ResponseEntity.ok(boxes);
    }

    @GetMapping("/{id}/battery")
    public ResponseEntity<Integer> checkBattery(@PathVariable("id") Long id) throws Exception {
        int level = boxService.checkBattery(id);
        return ResponseEntity.ok(level);
    }

    @PostMapping("/{id}/start-delivery")
    public ResponseEntity<Box> startDelivery(@PathVariable("id") Long id) throws Exception {
        Box box = boxService.startDelivery(id);
        return ResponseEntity.ok(box);
    }

    @PostMapping("/{id}/mark-delivered")
    public ResponseEntity<Box> markDelivered(@PathVariable("id") Long id) throws Exception {
        Box box = boxService.markDelivered(id);
        return ResponseEntity.ok(box);
    }

    @PostMapping("/{id}/start-return")
    public ResponseEntity<Box> startReturn(@PathVariable("id") Long id) throws Exception {
        Box box = boxService.startReturn(id);
        return ResponseEntity.ok(box);
    }

    @PostMapping("/{id}/complete-return")
    public ResponseEntity<Box> completeReturn(@PathVariable("id") Long id) throws Exception {
        Box box = boxService.completeReturn(id);
        return ResponseEntity.ok(box);
    }

    @PostMapping("/items")
    public ResponseEntity<Item> createItem(@Valid @RequestBody ItemRequest request) throws Exception {
        Item item = new Item();
        item.setName(request.getName());
        item.setWeight(request.getWeight());
        item.setCode(request.getCode());
        Item created = itemService.createItem(item);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/items")
    public ResponseEntity<List<ItemResponse>> getAllItems() {
        List<ItemResponse> items = itemService.getAllItems();
        return ResponseEntity.ok(items);
    }

    @GetMapping("/items/{id}")
    public ResponseEntity<ItemResponse> getItemById(@PathVariable("id") Long id) throws Exception {
        ItemResponse item = itemService.getItemById(id);
        return ResponseEntity.ok(item);
    }

    @GetMapping("/status")
    public ResponseEntity<List<BoxResponse>> getBoxesStatus() {
        return ResponseEntity.ok(boxService.getAllBoxesStatus());
    }
}
