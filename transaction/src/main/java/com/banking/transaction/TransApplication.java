package com.banking.transaction;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.banking.transaction.service.external")
public class TransApplication {

	public static void main(String[] args) {
        System.out.println("TransApplication");
		SpringApplication.run(TransApplication.class, args);
	}
}
