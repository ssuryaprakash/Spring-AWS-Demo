package com.aws.sample.springAwsDemo.model;

import java.time.LocalDateTime;

public class Order {
	
	private int id;
	private String orderName;
	private LocalDateTime orderdate;
	
	public Order() {
		
	}
	
	public Order(int id, String orderName, LocalDateTime orderdate) {
		super();
		this.id = id;
		this.orderName = orderName;
		this.orderdate = orderdate;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getOrderName() {
		return orderName;
	}
	public void setOrderName(String orderName) {
		this.orderName = orderName;
	}
	public LocalDateTime getOrderdate() {
		return orderdate;
	}
	public void setOrderdate(LocalDateTime orderdate) {
		this.orderdate = orderdate;
	}
	
	
	

}
