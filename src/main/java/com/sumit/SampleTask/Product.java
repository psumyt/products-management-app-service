package com.sumit.SampleTask;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// Product Entity
public class Product {
	
	// Fields - id, name, description, price
	private Long id;
	@NotBlank(message = "Name cannot be blank")
	private String name;
	@NotBlank(message = "Description cannot be blank")
	private String description;
	@NotNull(message = "Price cannot be null")
	private Double price;
	
	// Constructors
	public Product() {
	}
	
	public Product(Long id, String name, String description, Double price) {
		this.id = id;
		this.name = name;
		this.description = description;
		this.price = price;
	}
	
	// Getters and Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}
}
