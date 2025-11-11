package com.innoShop.InnoShop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class InnoShopApplication {

	public static void main(String[] args) {

        SpringApplication.run(InnoShopApplication.class, args);
	}

}
