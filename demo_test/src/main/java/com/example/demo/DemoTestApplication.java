package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoTestApplication.class, args);
		
		// added a comment
		System.out.println("Added Line One");
		System.out.println("Added Line Two");
		System.out.println("Added Line Three");
		
		
	}

}
