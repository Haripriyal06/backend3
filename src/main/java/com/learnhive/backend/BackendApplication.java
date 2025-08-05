package com.learnhive.backend;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.learnhive.backend")
public class BackendApplication {

	public static void main(String[] args) {
		System.out.println("🟡 Starting BackendApplication...");
		SpringApplication.run(BackendApplication.class, args);
		System.out.println("🟢 BackendApplication started successfully!");
	}

	@PostConstruct
	public void logDbInfo() {
		System.out.println("✅ Backend is running. Make sure the database is PostgreSQL.");
	}
}
