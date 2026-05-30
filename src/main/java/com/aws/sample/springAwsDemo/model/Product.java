package com.aws.sample.springAwsDemo.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class Product {
	
	private Integer prodId;
	
	@NotBlank(message = "prodName Required")
	private String prodName;
	
	@Min(value = 1, message = "price should not lessthan or zero")
	private Double price;
	
	@NotBlank(message = "prodType Required")
	private String prodType;

	public Integer getProdId() {
		return prodId;
	}

	public void setProdId(Integer prodId) {
		this.prodId = prodId;
	}

	public String getProdName() {
		return prodName;
	}

	public void setProdName(String prodName) {
		this.prodName = prodName;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getProdType() {
		return prodType;
	}

	public void setProdType(String prodType) {
		this.prodType = prodType;
	}
	
	

}
