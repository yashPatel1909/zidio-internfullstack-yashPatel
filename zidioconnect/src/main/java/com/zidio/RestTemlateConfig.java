package com.zidio;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;

@Configuration
public class RestTemlateConfig {


	@Bean
//    @LoadBalanced
	public RestTemplate restTeplate() {
		return new RestTemplate();
	}
}
