package com.webapi.restapi.controller.v1;

import com.webapi.restapi.controler.v1.BidController;
import com.webapi.restapi.entity.Bid;
import com.webapi.restapi.service.BidService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BidController.class)
public class BidControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BidService bidService;


    @Test
    public void testPlaceBid_Success() throws Exception {
        Bid bid = new Bid();
        bid.setBidId(100L);

        Mockito.when(bidService.processBid(Mockito.any())).thenReturn(bid);

        mockMvc.perform(post("/v1/bids/place")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"auctionId\":1, \"userId\":3, \"amount\":1500.0}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.bidId").value(100L));
    }

    @Test
    public void testPlaceBid_Fail_TooLow() throws Exception {
        // Mock the service to throw an exception (as it would in reality)
        Mockito.when(bidService.processBid(Mockito.any()))
                .thenThrow(new RuntimeException("Bid must be higher than the current bid"));

        mockMvc.perform(post("/v1/bids/place")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"auctionId\":1, \"userId\":3, \"amount\":10.0}"))
                .andExpect(status().isBadRequest());
    }
}

