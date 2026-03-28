package com.sprint.orderInventory.service;

import com.sprint.orderInventory.model.entity.Inventory;
import com.sprint.orderInventory.model.entity.OrderItem;
import com.sprint.orderInventory.model.dto.response.OrderInventoryDetailsDTO;
import com.sprint.orderInventory.model.dto.response.ShipmentProductCountDTO;
import com.sprint.orderInventory.repository.InventoryRepository;
import com.sprint.orderInventory.repository.OrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final OrderItemRepository orderItemRepository;

    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    public List<Inventory> getInventoryByStore(Integer storeId) {
        return inventoryRepository.findByStore_StoreId(storeId);
    }

    public Inventory getExactInventoryRecord(Integer storeId, Integer productId) {
        return inventoryRepository.findByStore_StoreIdAndProduct_ProductId(storeId, productId)
                .orElseThrow(() -> new RuntimeException("Inventory record not found for this store and product."));
    }

    public List<ShipmentProductCountDTO> getShipmentStatusWiseProductCount() {
        return orderItemRepository.countProductsByShipmentStatus();
    }

    public List<OrderInventoryDetailsDTO> getDetailedOrderProducts(Integer orderId) {
        return orderItemRepository.findDetailedOrderProducts(orderId);
    }

    public List<Inventory> getInventoryDataByOrderId(Integer orderId) {
        // FIXED: Calling findByOrderId to match the updated repository
        List<OrderItem> orderItems = orderItemRepository.findByOrderId(orderId);

        return orderItems.stream()
                .map(item -> inventoryRepository.findByStore_StoreIdAndProduct_ProductId(
                        item.getOrder().getStore().getStoreId(),
                        item.getProduct().getProductId()
                ).orElse(null))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    public List<Inventory> getInventoriesWithShipments() {
        return inventoryRepository.findAll();
    }

    @Transactional
    public void reduceStock(Integer storeId, Integer productId, int quantityToReduce) {
        Inventory inventory = getExactInventoryRecord(storeId, productId);
        if (inventory.getProductInventory() < quantityToReduce) {
            throw new RuntimeException("Insufficient stock! Available: " + inventory.getProductInventory());
        }
        inventory.setProductInventory(inventory.getProductInventory() - quantityToReduce);
        inventoryRepository.save(inventory);
    }
}