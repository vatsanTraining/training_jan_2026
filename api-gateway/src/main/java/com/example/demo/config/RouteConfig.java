package com.example.demo.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.demo.filters.MyGatewayFilter;

@Configuration
public class RouteConfig {

	

	
	@Bean
	RouteLocator handleRoutes(RouteLocatorBuilder builder,MyGatewayFilter custom) {
		
		
		 return builder.routes()
				   .route(p -> p.path("/api/v1/auth/**")
						   .filters(f -> f.filter(custom)).uri("lb://LOGIN-SERVICE"))
		           .route(p -> p.path("/api/v1/products/**")
		        		   .filters(f->f.filter(custom)).uri("lb://PRODUCT-SERVICE"))
	                .build();

		
	}
}


