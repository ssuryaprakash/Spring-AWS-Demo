package com.aws.sample.springAwsDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@SpringBootApplication
@RestController
public class SpringAwsDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringAwsDemoApplication.class, args);
	}
	
	/*
	 * @Bean public RestClient restClient() { return
	 * RestClient.builder().baseUrl("https://api.example.com").
	 * defaultHeader("Accept", "application/json").build(); }
	 */
	
	@GetMapping("/message")
	public ResponseEntity<String> message(){
		
		return ResponseEntity.ok("Spring Boot AWS Application......");
	}
	
	
}
