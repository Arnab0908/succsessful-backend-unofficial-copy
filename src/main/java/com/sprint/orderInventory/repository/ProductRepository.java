package com.sprint.orderInventory.repository;

import com.sprint.orderInventory.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findByProductNameContainingIgnoreCase(String productName);
    List<Product> findByBrandIgnoreCase(String brand);
    List<Product> findByColourIgnoreCase(String colour);
    List<Product> findByUnitPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
    List<Product> findBySizeIgnoreCase(String size);
    List<Product> findByRating(Integer rating);
}