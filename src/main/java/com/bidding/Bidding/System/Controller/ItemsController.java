package com.bidding.Bidding.System.Controller;

import com.bidding.Bidding.System.Model.Items;
import com.bidding.Bidding.System.Service.ItemsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
@RestController
public class ItemsController {
    private final ItemsService itemsService;
    public ItemsController(ItemsService itemsService)
    {
        this.itemsService=itemsService;
    }
    @GetMapping("/items")
    public List<Items> getAllItems(){
        return itemsService.getAllItems();
    }
}
