package com.sprint.orderInventory.controller;

import com.sprint.orderInventory.model.entity.Order;
import com.sprint.orderInventory.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;


    @GetMapping
    public ResponseEntity<?> getAllOrders() {
        try {
            return ResponseEntity.ok(orderService.getAllOrders());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An internal server error occurred while fetching all orders.");
        }
    }


    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody Order order) {
        try {

            if (order == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: The entire JSON body is empty or couldn't be parsed.");
            }
            if (order.getCustomer() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: The 'customer' object is missing or being ignored by Jackson.");
            }
            if (order.getStore() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: The 'store' object is missing or being ignored by Jackson.");
            }


            orderService.saveOrder(order);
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


    @PutMapping
    public ResponseEntity<?> updateOrder(@RequestBody Order order) {
        try {
            if (order == null || order.getOrderId() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Invalid request. Please provide valid order data for updating.");
            }
            orderService.saveOrder(order);
            return ResponseEntity.ok("Record Updated Successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid request. Please provide valid order data for updating.");
        }
    }


//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteOrder(@PathVariable Integer id) {
//        try {
//            Order existingOrder = orderService.getOrderById(id);
//            if (existingOrder == null) {
//                throw new RuntimeException("Not found");
//            }
//            orderService.deleteOrder(id);
//            return ResponseEntity.ok("Record deleted Successfully");
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                    .body("Order with the specified ID not found for deletion.");
//        }
//    }


    @GetMapping("/status")
    public ResponseEntity<?> getOrderStatusCount() {
        try {
            return ResponseEntity.ok(orderService.getOrderStatusCounts());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An internal server error occurred while fetching the count of orders by status.");
        }
    }


    @GetMapping("/store/{storeName}")
    public ResponseEntity<?> getOrdersByStoreName(@PathVariable String storeName) {
        try {
            var orders = orderService.getOrderDetailsByStoreName(storeName);
            if (orders == null || orders.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(orders);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Orders with the specified store name not found.");
        }
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderById(@PathVariable Integer id) {
        try {
            Order order = orderService.getOrderById(id);
            if (order == null) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Order with the specified ID not found.");
        }
    }


    @GetMapping("/customer/{customerId}")
    public ResponseEntity<?> getOrdersByCustomerId(@PathVariable Integer customerId) {
        try {
            var orders = orderService.getOrdersByCustomer(customerId);
            if (orders == null || orders.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(orders);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Orders for the specified customer ID not found.");
        }
    }


    @GetMapping("/{id}/cancel")
    public ResponseEntity<?> cancelOrder(@PathVariable Integer id) {
        try {
            orderService.cancelOrder(id);
            return ResponseEntity.ok("Order cancelled successfully.");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Order with the specified ID not found for cancellation.");
        }
    }


    @GetMapping("/status/{status}")
    public ResponseEntity<?> getOrdersByStatus(@PathVariable String status) {
        try {
            var orders = orderService.getOrdersByStatus(status);
            if (orders == null || orders.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(orders);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Orders with the specified status not found.");
        }
    }


    @GetMapping("/date/{startDate}/{endDate}")
    public ResponseEntity<?> getOrdersByDateRange(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        try {
            var orders = orderService.getOrdersByDateRange(startDate, endDate);
            if (orders == null || orders.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(orders);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Orders within the specified date range not found.");
        }
    }



    @GetMapping("/customer")
    public ResponseEntity<?> getOrdersByCustomerEmail(@RequestParam String email) {
        try {
            var orders = orderService.getOrdersByCustomerEmail(email);
            if (orders == null || orders.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(orders);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Orders for the specified customer email not found.");
        }
    }
}
