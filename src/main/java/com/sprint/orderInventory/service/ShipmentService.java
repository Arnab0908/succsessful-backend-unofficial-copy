package com.sprint.orderInventory.service;

import com.sprint.orderInventory.model.entity.Shipment;
import com.sprint.orderInventory.repository.ShipmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;

    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }

    public Shipment getShipmentById(Integer id) {
        return shipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shipment not found with id: " + id));
    }

    @Transactional
    public Shipment saveShipment(Shipment shipment) {
        return shipmentRepository.save(shipment);
    }

    @Transactional
    public void deleteShipment(Integer id) {
        shipmentRepository.deleteById(id);
    }

    public List<Shipment> getShipmentsByCustomer(Integer customerId) {
        return shipmentRepository.findByCustomer_CustomerId(customerId);
    }

    public List<Shipment> getShipmentsByStatus(String status) {
        return shipmentRepository.findByShipmentStatusIgnoreCase(status);
    }



    public List<Shipment> getCreatedShipments() {
        return shipmentRepository.findByShipmentStatusIgnoreCase("CREATED");
    }

    public List<Shipment> getInTransitShipments() {
        return shipmentRepository.findByShipmentStatusIgnoreCase("IN-TRANSIT");
    }

    public List<Shipment> getDeliveredShipments() {
        return shipmentRepository.findByShipmentStatusIgnoreCase("DELIVERED");
    }



    @Transactional
    public Shipment updateShipmentStatus(Integer shipmentId, String newStatus) {
        Shipment shipment = getShipmentById(shipmentId);


        List<String> validStatuses = List.of("CREATED", "SHIPPED", "IN-TRANSIT", "DELIVERED");
        if (!validStatuses.contains(newStatus.toUpperCase())) {
            throw new RuntimeException(
                    "Invalid shipment status: '" + newStatus + "'. " +
                            "Allowed values: CREATED, SHIPPED, IN-TRANSIT, DELIVERED"
            );
        }


        shipment.setShipmentStatus(newStatus.toUpperCase());
        return shipmentRepository.save(shipment);
    }
}