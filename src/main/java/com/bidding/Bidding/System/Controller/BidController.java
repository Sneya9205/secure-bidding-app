package com.bidding.Bidding.System.Controller;

import com.bidding.Bidding.System.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;

public class BidController {
    @Autowired
    UserService service;

   /* @PostMapping
    public void placeBid(double Amount,User bidder){
        return service.placeBid();
    }*/
}
