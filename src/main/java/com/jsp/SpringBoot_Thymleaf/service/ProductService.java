package com.jsp.SpringBoot_Thymleaf.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.SpringBoot_Thymleaf.entity.Product;
import com.jsp.SpringBoot_Thymleaf.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	ProductRepository productrepo;

	public Product save(Product p) {
		return productrepo.save(p);
	}

	public List<Product> findAll() {
		return productrepo.findAll();

	}

	public Product findById(int id) {
		Optional<Product> p = productrepo.findById(id);
		if (p.isPresent()) {
			return p.get();
		}
		return null;
	}

	public void deleteById(int id) {
		productrepo.deleteById(id);
	}

	// Search products by name
	public List<Product> searchByName(String name) {
		return productrepo.findByNameContainingIgnoreCase(name);
	}

	// Filter products by category
	public List<Product> findByCategory(String category) {
		return productrepo.findByCategory(category);
	}

	// Find low-stock products
	public List<Product> findLowStockProducts() {
		return productrepo.findByQuantityLessThanEqual(5);
	}
}
