package com.sprint.orderInventory.repository;

import com.sprint.orderInventory.model.entity.Shipment;
import com.sprint.orderInventory.model.dto.response.ShipmentCustomerCountDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, Integer> {

    List<Shipment> findByCustomer_CustomerId(Integer customerId);
    List<Shipment> findByShipmentStatusIgnoreCase(String status);

    @Query("""
           SELECT new com.sprint.orderInventory.model.dto.response.ShipmentCustomerCountDTO(
               s.shipmentStatus, 
               COUNT(DISTINCT s.customer.customerId)
           )
           FROM Shipment s
           GROUP BY s.shipmentStatus
           """)
    List<ShipmentCustomerCountDTO> countCustomersByShipmentStatus();
}