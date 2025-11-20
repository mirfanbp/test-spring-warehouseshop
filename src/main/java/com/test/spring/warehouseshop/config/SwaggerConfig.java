package com.test.spring.warehouseshop.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public GroupedOpenApi itemsApi() {
        return GroupedOpenApi.builder()
                .group("Items")
                .pathsToMatch("/api/items/**")
                .build();
    }

    @Bean
    public GroupedOpenApi variantsApi() {
        return GroupedOpenApi.builder()
                .group("Variants")
                .pathsToMatch("/api/variants/**")
                .build();
    }

    @Bean
    public GroupedOpenApi stockApi() {
        return GroupedOpenApi.builder()
                .group("Stock")
                .pathsToMatch("/api/stocks/**")
                .build();
    }

    @Bean
    public GroupedOpenApi ordersApi() {
        return GroupedOpenApi.builder()
                .group("Orders")
                .pathsToMatch("/api/orders/**")
                .build();
    }
}

