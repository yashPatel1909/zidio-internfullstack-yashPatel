package com.zidio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class UserSubscriptionStatusServiceApplication {
	public static void main(String[]args) {
		SpringApplication.run(UserSubscriptionStatusServiceApplication.class, args);
	}

}
