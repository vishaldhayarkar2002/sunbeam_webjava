package com.ecommerce.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Product {

	private Long productId;
	private String name;
	private String description;
	private LocalDate manufactureDate;
	private Double price;
	private Integer availableQuantity;
//	private Category category;
	private LocalDate creationDate;
	private LocalDateTime lastUpdated;
}
