package com.sprint.orderInventory.service;

import com.sprint.orderInventory.model.entity.OrderItem;
import com.sprint.orderInventory.repository.OrderItemRepository;
import com.sprint.orderInventory.model.dto.response.OrderInventoryDetailsDTO;
import com.sprint.orderInventory.model.dto.response.ShipmentProductCountDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;

    public List<OrderItem> getAllOrderItems() {
        return orderItemRepository.findAll();
    }

    public OrderItem getOrderItemByOrderId(Integer orderId) {
        return orderItemRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Item details for Order ID " + orderId + " not found."));
    }


    public OrderItem saveOrderItem(OrderItem orderItem) {

        if (orderItem.getLineItemId() != null && orderItem.getLineItemId() > 1) {
            throw new RuntimeException("Validation Failed: Line Item ID cannot exceed 1. " +
                    "This system only supports a single product per order.");
        }


        return orderItemRepository.save(orderItem);
    }

    public void deleteOrderItem(Integer orderId) {
        if (!orderItemRepository.existsById(orderId)) {
            throw new RuntimeException("Cannot delete: Order Item for ID " + orderId + " does not exist.");
        }
        orderItemRepository.deleteById(orderId);
    }



    public List<OrderInventoryDetailsDTO> getOrderDetails(Integer orderId) {
        return orderItemRepository.findDetailedOrderProducts(orderId);
    }

    public List<ShipmentProductCountDTO> getShipmentProductCounts() {
        return orderItemRepository.countProductsByShipmentStatus();
    }
}