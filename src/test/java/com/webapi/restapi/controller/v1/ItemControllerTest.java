package com.webapi.restapi.controller.v1;


import com.webapi.restapi.controler.v1.ItemController;
import com.webapi.restapi.dto.ItemDTO;
import com.webapi.restapi.entity.Category;
import com.webapi.restapi.entity.Item;
import com.webapi.restapi.entity.User;
import com.webapi.restapi.service.ItemService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ItemController.class)
class ItemControllerTest {

    @Autowired
    private MockMvc mockMvc;


    @MockBean
    private ItemService itemService;


    @Test
    void testGetAllItems_Success() throws Exception {
        // 1. Setup the User (Seller) to prevent NPE
        User seller = new User();
        seller.setUserId(1L);
        seller.setUsername("test_seller");

        // 2. Setup the Category to prevent NPE
        Category category = new Category();
        category.setCategoryId(1L);
        category.setName("Electronics");

        // 3. Setup the Item and link the Seller and Category

        Item item = new Item();
        item.setItemId(1L);
        item.setTitle("Laptop");
        item.setSeller(seller);    // <--- FIX: prevent NPE
        item.setCategory(category); // <--- FIX: prevent NPE
        ItemDTO itemDTO = new ItemDTO(item);

        // 4. Mock the service to return the ENTITY list, not the DTO list
        // The Controller is responsible for converting Entity -> DTO
        Mockito.when(itemService.findAllItems()).thenReturn(List.of(itemDTO));

        // 5. Perform the request
        mockMvc.perform(get("/v1/items"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].title").value("Laptop"));
    }


    @Test
    void testCreateItem_Success() throws Exception {
        Item item = new Item();
        item.setItemId(10L);
        item.setTitle("Camera");

        Category category = new Category();
        category.setCategoryId(1L);
        category.setDescription("Laptop");
        item.setCategory(category);

        User seller = new User();
        seller.setUserId(100L);
        seller.setUsername("alice_seller");
        item.setSeller(seller);

        ItemDTO itemDTO = new ItemDTO(item);

        Mockito.when(itemService.saveItem(Mockito.any())).thenReturn(itemDTO);

        mockMvc.perform(post("/v1/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Camera\", \"description\":\"Nice cam\", \"startingPrice\":100.0, \"categoryId\":1, \"sellerId\":1}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Camera"));
    }
}
