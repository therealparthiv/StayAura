package com.parthivprojects.stayaura;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class StayAuraApplication {

	public static void main(String[] args) {
		SpringApplication.run(StayAuraApplication.class, args);
	}

}
