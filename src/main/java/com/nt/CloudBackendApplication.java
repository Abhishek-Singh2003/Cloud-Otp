package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class CloudBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(CloudBackendApplication.class, args);
	}

}
