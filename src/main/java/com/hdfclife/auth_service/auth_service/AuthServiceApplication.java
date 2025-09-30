package com.hdfclife.auth_service.auth_service;

import com.hdfclife.auth_service.auth_service.config.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

//@SpringBootApplication
//public class AuthServiceApplication {
//
//	public static void main(String[] args) {
//		SpringApplication.run(AuthServiceApplication.class, args);
//	}
//
//}


@SpringBootApplication
@EnableDiscoveryClient
@EnableConfigurationProperties(JwtProperties.class) // Enables JWT properties binding
public class AuthServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AuthServiceApplication.class, args);
	}
}



//3JCuT6E6aKBZK1YrZyKQlw== -admin
//2NoOXNlta2C34SfhR4PoEA== -user