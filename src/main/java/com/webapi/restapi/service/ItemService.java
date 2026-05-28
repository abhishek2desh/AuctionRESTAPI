package com.webapi.restapi.service;


import com.webapi.restapi.dto.ItemDTO;
import com.webapi.restapi.entity.Category;
import com.webapi.restapi.entity.Item;
import com.webapi.restapi.entity.User;
import com.webapi.restapi.repository.CategoryRepository;
import com.webapi.restapi.repository.ItemRepository;
import com.webapi.restapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {
    private final ItemRepository itemRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public ItemService(ItemRepository itemRepository, CategoryRepository categoryRepository, UserRepository userRepository) {
        this.itemRepository = itemRepository;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    public ItemDTO saveItem(ItemDTO dto) {
        Item item = new Item();

        item.setTitle(dto.title);
        item.setDescription(dto.description);
        item.setStartingPrice(dto.startingPrice);
        Category category = categoryRepository.findById(dto.categoryId)
                .orElse(null);
        User seller = userRepository.findById(dto.sellerId)
                .orElse(null);

        item.setCategory(category);
        item.setSeller(seller);

        return new ItemDTO(itemRepository.save(item));
    }

    public List<ItemDTO> findAllItems() {
        List<Item> items = itemRepository.findAll();
        return items.stream()
                .map(ItemDTO::new)
                .toList();
    }

    public ItemDTO findItemById(Long id) {
        return new ItemDTO(itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item was not found")));
    }
}

