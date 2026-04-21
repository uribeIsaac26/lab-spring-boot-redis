package com.example.lab_spring_boot_redis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableCaching
@EnableAsync
public class LabSpringBootRedisApplication {

	public static void main(String[] args) {
		SpringApplication.run(LabSpringBootRedisApplication.class, args);
	}

}
