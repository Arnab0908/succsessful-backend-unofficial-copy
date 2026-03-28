package com.sprint.orderInventory.controller;

import com.sprint.orderInventory.model.entity.Store;
import com.sprint.orderInventory.service.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/stores")
@RequiredArgsConstructor
public class StoreController {

    private final StoreService storeService;

    @GetMapping
    public ResponseEntity<?> getAllStores() {
        return ResponseEntity.ok(storeService.getAllStores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStoreById(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(storeService.getStoreById(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Store not found.");
        }
    }

    @PostMapping
    public ResponseEntity<?> createStore(@RequestBody Store store) {
        try {
            storeService.saveStore(store);
            return ResponseEntity.status(HttpStatus.CREATED).body("Store Created Successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error creating store: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateStore(@PathVariable Integer id, @RequestBody Store store) {
        try {

            Store existing = storeService.getStoreById(id);


            store.setStoreId(id);


            storeService.saveStore(store);
            return ResponseEntity.ok("Store Updated Successfully");
        } catch (Exception e) {
            // 4. Reveal the secret!
            e.printStackTrace();
            Throwable rootCause = e;
            while (rootCause.getCause() != null && rootCause.getCause() != rootCause) {
                rootCause = rootCause.getCause();
            }
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Update Failed! Reason: " + rootCause.getMessage());
        }
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteStore(@PathVariable Integer id) {
//        try {
//            storeService.deleteStore(id);
//            return ResponseEntity.ok("Store Deleted Successfully");
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Store not found for deletion.");
//        }
//    }
}