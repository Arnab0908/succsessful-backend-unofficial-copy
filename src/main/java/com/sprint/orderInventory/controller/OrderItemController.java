package com.sprint.orderInventory.controller;

import com.sprint.orderInventory.model.entity.OrderItem;
import com.sprint.orderInventory.service.OrderItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/order-items")
@RequiredArgsConstructor
public class OrderItemController {

    private final OrderItemService orderItemService;

    @PostMapping
    public ResponseEntity<?> addOrderItem(@RequestBody OrderItem orderItem) {
        try {
            orderItemService.saveOrderItem(orderItem);
            return ResponseEntity.status(HttpStatus.CREATED).body("Order Item Added Successfully");
        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
        }
    }


//    @DeleteMapping("/{orderId}")
//    public ResponseEntity<?> deleteOrderItem(@PathVariable Integer orderId) {
//        try {
//            orderItemService.deleteOrderItem(orderId);
//            return ResponseEntity.ok("Order Item Removed Successfully");
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Item not found: " + e.getMessage());
//        }
//    }

    @GetMapping("/{orderId}/details")
    public ResponseEntity<?> getOrderInventoryDetails(@PathVariable Integer orderId) {
        var details = orderItemService.getOrderDetails(orderId);
        if (details == null || details.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No details found for Order ID: " + orderId);
        }
        return ResponseEntity.ok(details);
    }

    @GetMapping("/shipment-counts")
    public ResponseEntity<?> getShipmentCounts() {
        try {
            return ResponseEntity.ok(orderItemService.getShipmentProductCounts());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching counts.");
        }
    }
}