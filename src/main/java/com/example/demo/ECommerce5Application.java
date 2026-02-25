package com.example.demo;

import com.example.demo.config.SecurityConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ECommerce5Application {

    private final SecurityConfig securityConfig;

    ECommerce5Application(SecurityConfig securityConfig) {
        this.securityConfig = securityConfig;
    }

	public static void main(String[] args) {
		SpringApplication.run(ECommerce5Application.class, args);
		System.out.println("run with error");
	}

}
