package com.shivamdenge.Spring_Ai;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.ZoneId;

@SpringBootApplication
public class SpringAiApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringAiApplication.class, args);



	}
	@PostConstruct
	public void logTimezone() {
		System.out.println("JVM Timezone = " + ZoneId.systemDefault());
	}
}
