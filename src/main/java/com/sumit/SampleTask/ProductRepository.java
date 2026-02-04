package com.sumit.SampleTask;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {
	
	// In-memory list to store products
	List<Product> products = new ArrayList<>();
	// counter to generate unique IDs
	Long idCounter = 1L;
	
	// add a product
	public Product addProduct(Product product) {
		product.setId(idCounter++);
		products.add(product);
		return product;
	}
	
	// get a product by ID
	public Product getProduct(Long id) {
		return products.stream()
				.filter(p->p.getId().equals(id))
				.findFirst()
				.orElseThrow(()->new ProductNotFoundException("Product with id " + id + " not found"));
	}
	
}
