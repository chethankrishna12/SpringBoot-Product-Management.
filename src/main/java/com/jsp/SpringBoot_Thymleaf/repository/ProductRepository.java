
package com.jsp.SpringBoot_Thymleaf.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.SpringBoot_Thymleaf.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    // Search products by name
    List<Product> findByNameContainingIgnoreCase(String name);

    // Find products by category
    List<Product> findByCategory(String category);

    // Find products with quantity less than or equal to a given value
    List<Product> findByQuantityLessThanEqual(Integer quantity);

}
