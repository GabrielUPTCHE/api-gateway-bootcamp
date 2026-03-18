package com.apigatway.app.apigateway_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@PropertySource(value = "classpath:application.yaml", encoding = "UTF-8")
public class ApigatewayAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApigatewayAppApplication.class, args);
	}

}
