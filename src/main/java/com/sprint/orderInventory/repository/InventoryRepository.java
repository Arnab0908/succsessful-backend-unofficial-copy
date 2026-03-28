package com.sprint.orderInventory.repository;

import com.sprint.orderInventory.model.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Integer> {
    List<Inventory> findByStore_StoreId(Integer storeId);
    List<Inventory> findByProduct_ProductId(Integer productId);
    Optional<Inventory> findByStore_StoreIdAndProduct_ProductId(Integer storeId, Integer productId);
}