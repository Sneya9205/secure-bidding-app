package com.bidding.Bidding.System.Service;

import com.bidding.Bidding.System.Model.Items;
import com.bidding.Bidding.System.Repository.ItemsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemsService {
    private final ItemsRepository itemsRepository;
    public ItemsService(ItemsRepository itemsRepository){
        this.itemsRepository=itemsRepository;
    }

    public List<Items> getAllItems(){
        return itemsRepository.findAll();
    }


}
