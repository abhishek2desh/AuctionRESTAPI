package com.webapi.restapi.controler.v1;


import com.webapi.restapi.dto.ItemDTO;
import com.webapi.restapi.service.ItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping
    public ResponseEntity<ItemDTO> createItem(@RequestBody ItemDTO itemDto) {
        return ResponseEntity.ok(itemService.saveItem(itemDto));
    }

    @GetMapping
    public ResponseEntity<List<ItemDTO>> getAllItems() {

        return ResponseEntity.ok(itemService.findAllItems());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemDTO> getItem(@PathVariable Long id) {

        return ResponseEntity.ok(itemService.findItemById(id));
    }
}
