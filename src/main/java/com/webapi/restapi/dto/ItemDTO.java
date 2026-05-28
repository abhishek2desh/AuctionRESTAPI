package com.webapi.restapi.dto;

import com.webapi.restapi.entity.Item;

public class ItemDTO {
    public String title;
    public String description;
    public java.math.BigDecimal startingPrice;
    public Long categoryId;
    public Long sellerId;

    public ItemDTO() {
    }

    public ItemDTO(Item item) {
        title = item.getTitle();
        description = item.getDescription();
        startingPrice = item.getStartingPrice();
        sellerId = (item.getSeller() != null) ? item.getSeller().getUserId() : null;
        categoryId = (item.getCategory() != null) ? item.getCategory().getCategoryId() : null;
    }
}