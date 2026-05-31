package com.webapi.restapi.service;

import com.webapi.restapi.entity.Auction;
import com.webapi.restapi.entity.Item;
import com.webapi.restapi.repository.AuctionRepository;
import com.webapi.restapi.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuctionService {
    private final AuctionRepository auctionRepository;
    private final ItemRepository itemRepository;

    public AuctionService(AuctionRepository auctionRepository, ItemRepository itemRepository) {
        this.auctionRepository = auctionRepository;
        this.itemRepository = itemRepository;
    }

    public Auction initiateAuction(Long itemId) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        Auction auction = new Auction();
        auction.setItem(item);
        auction.setStartTime(LocalDateTime.now());
        auction.setEndTime(LocalDateTime.now().plusDays(7)); // Auction lasts 7 days
        auction.setCurrentBid(item.getStartingPrice());
        auction.setStatus("ACTIVE");

        return auctionRepository.save(auction);
    }

    public List<Auction> getActiveAuctions() {
        return auctionRepository.findByStatus("ACTIVE");
    }

    public Auction getAuctionById(Long id) {
        return auctionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Auction not found"));
    }
}
