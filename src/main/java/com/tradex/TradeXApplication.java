package com.tradex;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class TradeXApplication {

	public static void main(String[] args) {
		SpringApplication.run(TradeXApplication.class, args);
	}

}
