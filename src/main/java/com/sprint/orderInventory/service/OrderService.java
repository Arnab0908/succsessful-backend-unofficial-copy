package com.sprint.orderInventory.service;

import com.sprint.orderInventory.model.entity.Order;
import com.sprint.orderInventory.model.dto.response.OrderStatusCountDTO;
import com.sprint.orderInventory.model.dto.response.StoreOrderDTO;
import com.sprint.orderInventory.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Integer id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    @Transactional
    public Order saveOrder(Order order) {
        return orderRepository.save(order);
    }

    @Transactional
    public void deleteOrder(Integer id) {
        orderRepository.deleteById(id);
    }

    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByOrderStatusIgnoreCase(status);
    }

    public List<Order> getOrdersByCustomer(Integer customerId) {
        return orderRepository.findByCustomer_CustomerId(customerId);
    }

    public List<Order> getOrdersByCustomerEmail(String email) {
        return orderRepository.findByCustomer_EmailAddress(email);
    }

    public List<Order> getOrdersByDateRange(LocalDateTime start, LocalDateTime end) {
        return orderRepository.findByOrderTmsBetween(start, end);
    }

    @Transactional
    public Order cancelOrder(Integer orderId) {
        Order order = getOrderById(orderId);
        if ("COMPLETE".equalsIgnoreCase(order.getOrderStatus())) {
            throw new RuntimeException("Cannot cancel an already completed order.");
        }
        order.setOrderStatus("CANCELLED");
        return orderRepository.save(order);
    }
    public List<OrderStatusCountDTO> getOrderStatusCounts() {
        return orderRepository.countOrdersByStatus();
    }

    public List<StoreOrderDTO> getOrderDetailsByStoreName(String storeName) {
        return orderRepository.findOrderDetailsByStoreName(storeName);
    }
}
