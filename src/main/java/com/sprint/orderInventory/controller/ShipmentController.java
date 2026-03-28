package com.sprint.orderInventory.controller;

import com.sprint.orderInventory.model.entity.Shipment;
import com.sprint.orderInventory.service.ShipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/shipments")
@RequiredArgsConstructor
public class ShipmentController {

    private final ShipmentService shipmentService;


    @GetMapping
    public ResponseEntity<?> getAllShipments() {
        try {
            return ResponseEntity.ok(shipmentService.getAllShipments());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An internal server error occurred while fetching all shipments.");
        }
    }


    @GetMapping("/{shipment_id}")
    public ResponseEntity<?> getShipmentById(@PathVariable("shipment_id") Integer shipmentId) {
        try {
            Shipment shipment = shipmentService.getShipmentById(shipmentId);
            if (shipment == null) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(shipment);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Shipment with the specified ID not found.");
        }
    }


    @PostMapping
    public ResponseEntity<?> createShipment(@RequestBody Shipment shipment) {
        try {

            if (shipment == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: The entire JSON body is empty.");
            }
            if (shipment.getCustomer() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: The 'customer' object is missing or ignored.");
            }
            if (shipment.getStore() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: The 'store' object is missing or ignored.");
            }
            if (shipment.getDeliveryAddress() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: Delivery address is missing.");
            }
            if (shipment.getShipmentStatus() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: Shipment status is missing.");
            }


            shipmentService.saveShipment(shipment);
            return ResponseEntity.status(HttpStatus.CREATED).body("Record Created Successfully");

        } catch (Exception e) {

            Throwable rootCause = e;
            while (rootCause.getCause() != null && rootCause.getCause() != rootCause) {
                rootCause = rootCause.getCause();
            }
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Backend Crash! Reason: " + rootCause.getMessage());
        }
    }


    @PutMapping("/{shipment_id}")
    public ResponseEntity<?> updateShipment(
            @PathVariable("shipment_id") Integer shipmentId,
            @RequestBody Shipment shipment) {
        try {
            if (shipment == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Invalid request. Please provide valid shipment data for updating.");
            }
            // Ensure the ID in the path is used, not whatever is in the body
            shipment.setShipmentId(shipmentId);
            shipmentService.saveShipment(shipment);
            return ResponseEntity.ok("Record Updated Successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid request. Please provide valid shipment data for updating.");
        }
    }

//    @DeleteMapping("/{shipment_id}")
//    public ResponseEntity<?> deleteShipment(@PathVariable("shipment_id") Integer shipmentId) {
//        try {
//            // Verify it exists before deletion — getShipmentById throws if not found
//            shipmentService.getShipmentById(shipmentId);
//            shipmentService.deleteShipment(shipmentId);
//            return ResponseEntity.ok("Record deleted Successfully");
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                    .body("Shipment with the specified ID not found for deletion.");
//        }
//    }


    @PatchMapping("/{shipment_id}/status")
    public ResponseEntity<?> updateShipmentStatus(
            @PathVariable("shipment_id") Integer shipmentId,
            @RequestParam String status) {
        try {
            Shipment updated = shipmentService.updateShipmentStatus(shipmentId, status);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while updating the shipment status.");
        }
    }


    @GetMapping("/customer/{customerId}")
    public ResponseEntity<?> getShipmentsByCustomer(@PathVariable Integer customerId) {
        try {
            List<Shipment> shipments = shipmentService.getShipmentsByCustomer(customerId);
            if (shipments.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(shipments);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No shipments found for customer ID: " + customerId);
        }
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<?> getShipmentsByStatus(@PathVariable String status) {
        try {
            List<Shipment> shipments = shipmentService.getShipmentsByStatus(status);
            if (shipments.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(shipments);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No shipments found with status: " + status);
        }
    }


    @GetMapping("/status/created")
    public ResponseEntity<?> getCreatedShipments() {
        try {
            List<Shipment> shipments = shipmentService.getCreatedShipments();
            if (shipments.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(shipments);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No shipments found with status CREATED.");
        }
    }


    @GetMapping("/status/in-transit")
    public ResponseEntity<?> getInTransitShipments() {
        try {
            List<Shipment> shipments = shipmentService.getInTransitShipments();
            if (shipments.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(shipments);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No shipments found with status IN-TRANSIT.");
        }
    }

    @GetMapping("/status/delivered")
    public ResponseEntity<?> getDeliveredShipments() {
        try {
            List<Shipment> shipments = shipmentService.getDeliveredShipments();
            if (shipments.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(shipments);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No shipments found with status DELIVERED.");
        }
    }

}