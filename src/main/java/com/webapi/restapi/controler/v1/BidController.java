package com.webapi.restapi.controler.v1;


import com.webapi.restapi.dto.BidDTO;
import com.webapi.restapi.service.BidService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/bids")
public class BidController {

    private final BidService bidService;

    public BidController(BidService bidService) {
        this.bidService = bidService;
    }

    @Operation(summary = "Place a bid on an auction",
            description = "Increases the current bid of an item. Fails if the bid is lower than the current price or auction is closed.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Bid placed successfully"),
            @ApiResponse(responseCode = "400", description = "Bid amount too low or Auction closed"),
            @ApiResponse(responseCode = "429", description = "Rate limit exceeded")
    })

    @PostMapping("/place")
    public ResponseEntity<?> placeBid(@RequestBody BidDTO bidDto) {
        try {
            // Logic inside bidService handles currentBid check and @Version locking
            return ResponseEntity.ok(bidService.processBid(bidDto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}

