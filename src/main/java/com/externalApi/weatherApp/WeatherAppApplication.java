package com.externalApi.weatherApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class WeatherAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(WeatherAppApplication.class, args);
	}
	
	// This makes RestTemplate available for injection anywhere in your app
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

}
