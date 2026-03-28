package com.sprint.orderInventory.controller;

import com.sprint.orderInventory.model.entity.Customer;
import com.sprint.orderInventory.model.dto.response.CustomerResponseDTO;
import com.sprint.orderInventory.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;


    private CustomerResponseDTO mapToDTO(Customer customer) {
        return new CustomerResponseDTO(
                customer.getCustomerId(),
                customer.getFullName(),
                customer.getEmailAddress()
        );
    }


    @GetMapping
    public ResponseEntity<List<CustomerResponseDTO>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }


    @PostMapping
    public ResponseEntity<String> addCustomer(@RequestBody Customer customer) {
        if (customer == null || customer.getEmailAddress() == null || customer.getFullName() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid request: Missing required fields.");
        }
        customerService.createCustomer(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body("Record Created Successfully");
    }


    @PutMapping
    public ResponseEntity<String> updateCustomer(@RequestBody Customer customer) {
        if (customer == null || customer.getCustomerId() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid request: Missing Customer ID.");
        }
        customerService.updateCustomer(customer);
        return ResponseEntity.ok("Record Updated Successfully");
    }

//
//    @DeleteMapping
//    public ResponseEntity<String> deleteCustomer(@RequestBody Customer customer) {
//        if (customer == null || customer.getCustomerId() == null) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid request: Missing Customer ID.");
//        }
//        customerService.deleteCustomer(customer.getCustomerId());
//        return ResponseEntity.ok("Record deleted Successfully");
//    }


    @GetMapping("/email/{emailId}")
    public ResponseEntity<CustomerResponseDTO> getCustomerByEmail(@PathVariable String emailId) {
        Customer customer = customerService.getCustomerByEmail(emailId);
        return ResponseEntity.ok(mapToDTO(customer));
    }


    @GetMapping("/name/{name}")
    public ResponseEntity<List<CustomerResponseDTO>> searchCustomersByName(@PathVariable String name) {
        var customers = customerService.searchCustomersByName(name);
        if (customers.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(customers);
    }


    @GetMapping("/shipment/status")
    public ResponseEntity<?> getShipmentStatusCustomerCount() {
        return ResponseEntity.ok(customerService.getShipmentStatusWiseCustomerCount());
    }


    @GetMapping("/{custId}/order")
    public ResponseEntity<CustomerResponseDTO> getCustomerOrders(@PathVariable Integer custId) {
        Customer customer = (Customer) customerService.getCustomerWithOrders(custId);
        return ResponseEntity.ok(mapToDTO(customer));
    }


    @GetMapping("/{custId}/shipment")
    public ResponseEntity<CustomerResponseDTO> getCustomerShipments(@PathVariable Integer custId) {
        Customer customer = (Customer) customerService.getCustomerWithShipments(custId);
        return ResponseEntity.ok(mapToDTO(customer));
    }


    @GetMapping("/shipments/pending")
    public ResponseEntity<List<CustomerResponseDTO>> getCustomersWithPendingShipments() {
        return ResponseEntity.ok(customerService.getCustomersWithPendingShipments());
    }


    @GetMapping("/orders/completed")
    public ResponseEntity<List<CustomerResponseDTO>> getCustomersWithCompletedOrders() {
        return ResponseEntity.ok(customerService.getCustomersWithCompletedOrders());
    }


    @GetMapping("/orders/quantity/{min}/{max}")
    public ResponseEntity<List<CustomerResponseDTO>> getCustomersByOrderQuantityRange(
            @PathVariable Integer min,
            @PathVariable Integer max) {

        if (min < 0 || max < min) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.ok(customerService.getCustomersByOrderQuantityRange(min, max));
    }
}