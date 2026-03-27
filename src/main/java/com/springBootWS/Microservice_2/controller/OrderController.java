package com.springBootWS.Microservice_2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.springBootWS.Microservice_2.dto.ProductDto;
import com.springBootWS.Microservice_2.feign.OrderFeignClient;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
public class OrderController {
	
	private RestTemplate restTemplate;
	private WebClient webClient;
	private OrderFeignClient feignClient;
	
	public OrderController(RestTemplate restTemplate, WebClient.Builder webClientBuilder,OrderFeignClient feignClient) {
		this.feignClient=feignClient;
		this.webClient=webClientBuilder.build();
		this.restTemplate=restTemplate;
	}
	
	@GetMapping("/orders/product/{id}")
	public ProductDto getOrderById(@PathVariable Long id) {
		//below is using Rest Template
	//	return restTemplate.getForObject("http://Microservice-1/api/products/"+id, ProductDto.class);
		
		//Below is using webclient
//		return webClient.get()
//				.uri("http://Microservice-1/api/products/"+id)
//				.retrieve()
//				.bodyToMono(ProductDto.class)
//				.block();
		
		//Below is using feign client
		
		return feignClient.getProductById(id);
	}
	
	@GetMapping("/orders/circuit/{id}")
	@CircuitBreaker(name = "Microservice-1",fallbackMethod = "fallbackGetOrderById")
	public ProductDto getOrderByCircuitBreaker(@PathVariable Long id) {
		//return feignClient.getProductById(id);
		return restTemplate.getForObject("http://Microservice-1/api/products/"+id, ProductDto.class);

	}

	public String fallbackGetOrderById(Long id,Throwable t) {
		System.out.println("Fallback executed: "+t.getMessage());
		return "Something went wrong. Please try again later.";
	}

}
