package com.sumit.SampleTask;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
	
	private final ProductRepository productRepository;
	
	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}
	
	// add a product
	public Product addProduct(Product product) {
		return productRepository.addProduct(product);
	}
	
	// get a product by ID
	public Product getProduct(Long id) {
		return productRepository.getProduct(id);
	}
}
