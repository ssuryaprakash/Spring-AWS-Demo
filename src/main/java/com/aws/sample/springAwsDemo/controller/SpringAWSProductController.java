package com.aws.sample.springAwsDemo.controller;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aws.sample.springAwsDemo.model.Product;
import com.aws.sample.springAwsDemo.services.ProductService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("/aws")
@Validated
public class SpringAWSProductController {
	
	private Logger log = LoggerFactory.getLogger(SpringAWSProductController.class);
	
	@Autowired
	private ProductService productServices;
	
	@PostMapping("/product")
	public ResponseEntity<?> saveProduct(@Valid @RequestBody Product product) {
		
		try {
			log.info("Controller save Product");
			return ResponseEntity.ok(productServices.saveProduct(product));
		}catch (Exception e) {
			log.error("Exception : ", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build() ;
		}
		
	}
	
	@GetMapping("/product")
	public ResponseEntity<?> loadProduct(@NotBlank(message = "Should not Empty") @RequestParam String name) {
		
		try {
			log.info("Controller load Product");
			return ResponseEntity.ok(productServices.getProduct(name));
		}catch (Exception e) {
			log.error("Exception : ", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build() ;
		}
		
	}
	
	@PatchMapping("/product/{id}")
	public ResponseEntity<?> saveProduct(@Valid @RequestBody Product product, @PathVariable("id") @Min(value = 1, message = "id must be greater than 0") Integer id) {
		try {
			log.info("Controller patch Product: "+id);
			product.setProdId(id);
			return ResponseEntity.ok(productServices.saveProduct(product));
		}catch (Exception e) {
			log.error("Exception : ", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build() ;
		}
		
	}

}
