package com.example.redis_01.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class Redis01Application {

	public static void main(String[] args) {
		SpringApplication.run(Redis01Application.class, args);
	}

}
