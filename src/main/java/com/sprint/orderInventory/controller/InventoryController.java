package com.sprint.orderInventory.controller;

import com.sprint.orderInventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;


    @GetMapping
    public ResponseEntity<?> getInventory(@RequestParam(value = "storeid", required = false) Integer storeId) {
        if (storeId != null) {
            try {
                var result = inventoryService.getInventoryByStore(storeId);
                // Safe check for Object types
                if (result == null || (result instanceof List && ((List<?>) result).isEmpty())) {
                    throw new RuntimeException("Not found");
                }
                return ResponseEntity.ok(result);
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Inventory records matching the specified store ID not found.");
            }
        }

        try {
            return ResponseEntity.ok(inventoryService.getAllInventory());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An internal server error occurred while fetching all inventory records.");
        }
    }


    @GetMapping("/shipment")
    public ResponseEntity<?> getInventoriesMatchingShipments() {
        try {
            return ResponseEntity.ok(inventoryService.getInventoriesWithShipments());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An internal server error occurred while fetching inventory records matching shipments.");
        }
    }


    @GetMapping("/{orderid}")
    public ResponseEntity<?> getInventoryByOrderId(@PathVariable Integer orderid) {
        try {
            var result = inventoryService.getInventoryDataByOrderId(orderid);
            if (result == null || (result instanceof List && ((List<?>) result).isEmpty())) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Store, product, and customer data for the specified order ID not found.");
        }
    }


    @GetMapping("/shipment/status-count")
    public ResponseEntity<?> getShipmentStatusCount() {
        try {
            return ResponseEntity.ok(inventoryService.getShipmentStatusWiseProductCount());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An internal server error occurred while fetching the count of shipment status and sold products.");
        }
    }


    @GetMapping("/{orderid}/details")
    public ResponseEntity<?> getOrderInventoryDetails(@PathVariable Integer orderid) {
        try {
            var result = inventoryService.getDetailedOrderProducts(orderid);
            if (result == null || result.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("List of products in the specified order ID not found with store details, shipment status, and total amount.");
        }
    }


    @GetMapping("/product/{productId}/store/{storeId}")
    public ResponseEntity<?> getInventoryForProductAndStore(
            @PathVariable Integer productId,
            @PathVariable Integer storeId) {
        try {
            var result = inventoryService.getExactInventoryRecord(storeId, productId);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Inventory records for the specified product and store not found.");
        }
    }
}
