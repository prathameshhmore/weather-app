package com.externalApi.weatherApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.externalApi.weatherApp.model.WeatherResponseDto;

@Service
public class WeatherService {
	
	private static final Logger logger = LoggerFactory.getLogger(WeatherService.class);
	
	@Value("${weather.api.url}")
    private String apiUrl;

    @Value("${weather.api.key}")
    private String apiKey;
	
	private final RestTemplate restTemplate;
	
	@Autowired
	public WeatherService(RestTemplate restTemplate) {
		this.restTemplate=restTemplate;
	}

	public WeatherResponseDto getWeatherData(String city) {
		// Build URL: https://api.weather.com/v1/current?city=New%20York&key=secret123
		//professional, robust way to construct a URL dynamically
		String url = UriComponentsBuilder.fromUriString(apiUrl)
                .queryParam("q", city)
                .queryParam("key", apiKey)
                .queryParam("aqi", "yes") // You must ask for air quality explicitly!
                .build()
                .toUriString();
		logger.info("Calling URL: {}", url); // You will see 'q=Pune' in the logs now
        try {
        	logger.info("@@@@@@@@@@@@@");
        	String rawJson = restTemplate.getForObject(url, String.class);
            logger.info("RAW API RESPONSE: {}", rawJson);
            logger.info("###############");
            return restTemplate.getForObject(url, WeatherResponseDto.class);
        } catch (RestClientException e) {
            // Log the error and return an empty/error object
        	logger.error("API Call Failed: {}", e.getMessage(), e);
            return new WeatherResponseDto(); 
        }
	}

}
