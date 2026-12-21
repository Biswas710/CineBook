package com.bookingsystem.Cinebook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class CineBookApplication {

	public static void main(String[] args) {
		SpringApplication.run(CineBookApplication.class, args);
	}
}
