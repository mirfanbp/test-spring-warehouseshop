package com.test.spring.warehouseshop;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@OpenAPIDefinition(
		info = @Info(
				title = "Warehouse Shop API",
				version = "1.0.0",
				description = "API documentation for Warehouse Shop backend project"
		)
)
@SpringBootApplication
@EnableJpaAuditing
public class TestSpringWarehouseShopApplication {

	public static void main(String[] args) {
		SpringApplication.run(TestSpringWarehouseShopApplication.class, args);
	}

}
