package com.springBootWS.Microservice_2.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.springBootWS.Microservice_2.dto.ProductDto;

@FeignClient(name="Microservice-1")
public interface OrderFeignClient {

	@GetMapping("/api/products/{id}")
	ProductDto getProductById(@PathVariable Long id);
}
