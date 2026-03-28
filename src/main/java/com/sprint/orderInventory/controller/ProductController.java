package com.sprint.orderInventory.controller;

import com.sprint.orderInventory.model.entity.Product;
import com.sprint.orderInventory.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;


    @GetMapping
    public ResponseEntity<?> getAllProducts() {
        try {
            return ResponseEntity.ok(productService.getAllProducts());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An internal server error occurred while fetching all products.");
        }
    }


    @PostMapping
    public ResponseEntity<?> addProduct(@RequestBody Product product) {
        try {
            if (product == null || product.getProductName() == null
                    || product.getUnitPrice() == null || product.getBrand() == null
                    || product.getColour() == null || product.getSize() == null
                    || product.getRating() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Invalid request. Please provide all required product fields.");
            }
            productService.saveProduct(product);
            return ResponseEntity.status(HttpStatus.CREATED).body("Record Created Successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid request. Please provide valid product data.");
        }
    }

    @PutMapping
    public ResponseEntity<?> updateProduct(@RequestBody Product product) {
        try {
            if (product == null || product.getProductId() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Invalid request. Please provide a valid product ID for updating.");
            }
            productService.saveProduct(product);
            return ResponseEntity.ok("Record Updated Successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid request. Please provide valid product data for updating.");
        }
    }


//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteProduct(@PathVariable Integer id) {
//        try {
//            // Verify exists before attempting delete
//            productService.getProductById(id);
//            productService.deleteProduct(id);
//            return ResponseEntity.ok("Record deleted Successfully");
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                    .body("Product with the specified ID not found for deletion.");
//        }
//    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(productService.getProductById(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Product with the specified ID not found.");
        }
    }


    @GetMapping("/search/{name}")
    public ResponseEntity<?> searchProductsByName(@PathVariable String name) {
        try {
            List<Product> products = productService.searchProductsByName(name);
            if (products.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No products found matching the name: " + name);
        }
    }


    @GetMapping("/brand/{brand}")
    public ResponseEntity<?> getProductsByBrand(@PathVariable String brand) {
        try {
            List<Product> products = productService.getProductsByBrand(brand);
            if (products.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No products found for brand: " + brand);
        }
    }


    @GetMapping("/colour/{colour}")
    public ResponseEntity<?> getProductsByColour(@PathVariable String colour) {
        try {
            List<Product> products = productService.getProductsByColour(colour);
            if (products.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No products found for colour: " + colour);
        }
    }


    @GetMapping("/size/{size}")
    public ResponseEntity<?> getProductsBySize(@PathVariable String size) {
        try {
            List<Product> products = productService.getProductsBySize(size);
            if (products.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No products found for size: " + size);
        }
    }


    @GetMapping("/rating/{rating}")
    public ResponseEntity<?> getProductsByRating(@PathVariable Integer rating) {
        try {
            List<Product> products = productService.getProductsByRating(rating);
            if (products.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No products found with rating: " + rating);
        }
    }


    @GetMapping("/price/{min}/{max}")
    public ResponseEntity<?> getProductsByPriceRange(
            @PathVariable BigDecimal min,
            @PathVariable BigDecimal max) {
        try {
            if (min.compareTo(BigDecimal.ZERO) < 0 || max.compareTo(min) < 0) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Invalid price range. Min must be >= 0 and Max must be >= Min.");
            }
            List<Product> products = productService.getProductsByPriceRange(min, max);
            if (products.isEmpty()) {
                throw new RuntimeException("Not found");
            }
            return ResponseEntity.ok(products);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No products found within the specified price range.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid price range provided.");
        }
    }

    @GetMapping("/sort/{field}")
    public ResponseEntity<?> getSortedProducts(@PathVariable String field) {
        try {
            return ResponseEntity.ok(productService.getSortedProducts(field));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid sort field: " + field + ". Please provide a valid product field name.");
        }
    }

}