package com.bidding.Bidding.System.Repository;

import com.bidding.Bidding.System.Model.Items;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemsRepository extends JpaRepository<Items,Long> {
}
