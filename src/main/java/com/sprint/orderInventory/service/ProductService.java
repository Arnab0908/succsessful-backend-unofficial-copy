package com.sprint.orderInventory.service;

import com.sprint.orderInventory.model.entity.Product;
import com.sprint.orderInventory.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }



    public List<Product> searchProductsByName(String name) {
        return productRepository.findByProductNameContainingIgnoreCase(name);
    }

    public List<Product> getProductsByBrand(String brand) {
        return productRepository.findByBrandIgnoreCase(brand);
    }

    public List<Product> getProductsByColour(String colour) {
        return productRepository.findByColourIgnoreCase(colour);
    }

    public List<Product> getProductsBySize(String size) {
        return productRepository.findBySizeIgnoreCase(size);
    }

    public List<Product> getProductsByRating(Integer rating) {
        return productRepository.findByRating(rating);
    }

    public List<Product> getProductsByPriceRange(BigDecimal min, BigDecimal max) {
        return productRepository.findByUnitPriceBetween(min, max);
    }

    public List<Product> getSortedProducts(String field) {
        return productRepository.findAll(Sort.by(Sort.Direction.ASC, field));
    }

    @Transactional
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Transactional
    public void deleteProduct(Integer id) {
        productRepository.deleteById(id);
    }
}