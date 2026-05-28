package com.webapi.restapi.service;

import com.webapi.restapi.dto.BidDTO;
import com.webapi.restapi.entity.Auction;
import com.webapi.restapi.entity.Bid;
import com.webapi.restapi.entity.User;
import com.webapi.restapi.repository.AuctionRepository;
import com.webapi.restapi.repository.BidRepository;
import com.webapi.restapi.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class BidService {

    private final BidRepository bidRepository;

    private final AuctionRepository auctionRepository;

    private final UserRepository userRepository;

    public BidService(BidRepository bidRepository, AuctionRepository auctionRepository, UserRepository userRepository) {
        this.bidRepository = bidRepository;
        this.auctionRepository = auctionRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Bid processBid(BidDTO dto) {
        // 1. Fetch Auction and User
        Auction auction = auctionRepository.findById(dto.auctionId)
                .orElseThrow(() -> new RuntimeException("Auction not found"));
        User user = userRepository.findById(dto.userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Validation: Is auction still active?
        if (!"ACTIVE".equals(auction.getStatus())) {
            throw new RuntimeException("This auction is no longer active");
        }
        if (LocalDateTime.now().isAfter(auction.getEndTime())) {
            auction.setStatus("CLOSED");
            auctionRepository.save(auction);
            throw new RuntimeException("Auction has ended");
        }

        // 3. Validation: Is the bid high enough?
        if (dto.amount.compareTo(auction.getCurrentBid()) <= 0) {
            throw new RuntimeException("Bid must be higher than the current bid: " + auction.getCurrentBid());
        }

        // 4. Update Auction (This is where @Version prevents double-bidding)
        auction.setCurrentBid(dto.amount);
        auctionRepository.save(auction);

        // 5. Save the Bid record
        Bid bid = new Bid();
        bid.setAuction(auction);
        bid.setUser(user);
        bid.setBidAmount(dto.amount);
        bid.setBidTime(LocalDateTime.now());

        return bidRepository.save(bid);
    }
}
