package com.aws.sample.springAwsDemo.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.aws.sample.springAwsDemo.controller.SpringAWSProductController;
import com.aws.sample.springAwsDemo.model.Product;

@Service
public class ProductService {

	private Logger log = LoggerFactory.getLogger(SpringAWSProductController.class);
	
	public Product saveProduct(Product product) {
		
		Product response = new Product();
		response.setProdId(product.getProdId() == null ? 1 : product.getProdId());
		response.setPrice(product.getPrice());
		response.setProdName(product.getProdName());
		response.setProdType(product.getProdType());
		
		log.info("succussfullySaved");
		
		return response;
	}
	
public Product getProduct(String name) {
		
		Product response = new Product();
		response.setProdId(2);
		response.setPrice(150.50);
		response.setProdName(name);
		response.setProdType("Electronics");
		log.info("load products: "+name);
		
		return response;
	}
}
