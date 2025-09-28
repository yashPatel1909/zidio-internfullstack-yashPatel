package com.zidio;

import org.springframework.boot.SpringApplication;




import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;



import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Base64;

@SpringBootApplication
@EntityScan(basePackages = "com.zidio.entity")
@EnableEurekaServer
public class ZidioconnectApplication {

	public static void main(String[] args) {
		SpringApplication.run(ZidioconnectApplication.class, args);
		

	}

}
