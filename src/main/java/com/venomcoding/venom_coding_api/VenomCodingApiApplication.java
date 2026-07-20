package com.venomcoding.venom_coding_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class VenomCodingApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(VenomCodingApiApplication.class, args);
	}

}
