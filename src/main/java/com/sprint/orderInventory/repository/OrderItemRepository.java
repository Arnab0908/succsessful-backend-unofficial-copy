package com.sprint.orderInventory.repository;

import com.sprint.orderInventory.model.entity.OrderItem;
import com.sprint.orderInventory.model.dto.response.OrderInventoryDetailsDTO;
import com.sprint.orderInventory.model.dto.response.ShipmentProductCountDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {


    List<OrderItem> findByOrderId(Integer orderId);

    @Query("""
       SELECT new com.sprint.orderInventory.model.dto.response.OrderInventoryDetailsDTO(
           p.productName,
           c.fullName,
           s.storeName,
           s.physicalAddress,
           sh.shipmentStatus,
           (oi.unitPrice * oi.quantity)
       )
       FROM OrderItem oi
       JOIN oi.order o
       JOIN oi.product p
       JOIN o.store s
       JOIN o.customer c
       LEFT JOIN Shipment sh ON sh.customer.customerId = c.customerId
                             AND sh.store.storeId = s.storeId
       WHERE o.orderId = :orderId
       """)
    List<OrderInventoryDetailsDTO> findDetailedOrderProducts(@Param("orderId") Integer orderId);

    @Query("""
       SELECT new com.sprint.orderInventory.model.dto.response.ShipmentProductCountDTO(
           sh.shipmentStatus,
           SUM(oi.quantity)
       )
       FROM OrderItem oi
       JOIN oi.order o
       JOIN Shipment sh ON sh.customer.customerId = o.customer.customerId
                        AND sh.store.storeId = o.store.storeId
       GROUP BY sh.shipmentStatus
       """)
    List<ShipmentProductCountDTO> countProductsByShipmentStatus();
}