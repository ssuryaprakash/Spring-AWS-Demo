package com.aws.sample.springAwsDemo.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aws.sample.springAwsDemo.model.Order;

import jakarta.validation.constraints.NotBlank;


@RestController
@RequestMapping("/aws")
public class SpringAWSOrderController {
	
	private Logger log = LoggerFactory.getLogger(SpringAWSOrderController.class);

	@GetMapping("/order")
	public ResponseEntity<?> getProducts(@NotBlank(message = "Product Name should not blank") @RequestParam String name){
		
		try {
			log.info("requested order: {}", name);
			List<Order> products = List.of(new Order(1, "Mobile", LocalDateTime.now()), new Order(2, "HeadSet", LocalDateTime.now()));
			return ResponseEntity.ok(products);
			
		}catch (Exception e) {
			log.error("error for order: {}", name);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error");
		}
	}
}
