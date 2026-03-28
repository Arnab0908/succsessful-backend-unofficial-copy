package com.sprint.orderInventory.repository;

import com.sprint.orderInventory.model.entity.Order;
import com.sprint.orderInventory.model.dto.response.OrderStatusCountDTO;
import com.sprint.orderInventory.model.dto.response.StoreOrderDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {

    List<Order> findByOrderStatusIgnoreCase(String status);
    List<Order> findByStore_StoreId(Integer storeId);
    List<Order> findByCustomer_CustomerId(Integer customerId);
    List<Order> findByCustomer_EmailAddress(String email);
    List<Order> findByOrderTmsBetween(LocalDateTime startDate, LocalDateTime endDate);

    @Query("""
           SELECT new com.sprint.orderInventory.model.dto.response.OrderStatusCountDTO(
               o.orderStatus, 
               COUNT(o)
           )
           FROM Order o
           GROUP BY o.orderStatus
           """)
    List<OrderStatusCountDTO> countOrdersByStatus();

    @Query("""
           SELECT new com.sprint.orderInventory.model.dto.response.StoreOrderDTO(
               o.orderId, 
               o.orderStatus, 
               s.storeName, 
               s.webAddress
           )
           FROM Order o
           JOIN o.store s
           WHERE s.storeName = :storeName
           """)
    List<StoreOrderDTO> findOrderDetailsByStoreName(@Param("storeName") String storeName);
}
