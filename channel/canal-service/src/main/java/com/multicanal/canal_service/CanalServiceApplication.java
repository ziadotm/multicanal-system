package com.multicanal.canal_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class CanalServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CanalServiceApplication.class, args);
	}

}
