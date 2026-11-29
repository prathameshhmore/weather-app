package com.externalApi.weatherApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.externalApi.weatherApp.model.WeatherResponseDto;
import com.externalApi.weatherApp.service.WeatherService;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {
	
	private final WeatherService weatherService;
	
	@Autowired
	public WeatherController(WeatherService weatherService) {
		this.weatherService=weatherService;
	}
	
	@GetMapping("/{city}")
	public ResponseEntity<WeatherResponseDto> getWeather(@PathVariable String city){
		
		WeatherResponseDto data = weatherService.getWeatherData(city);
        
        if (data == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(data);
	}

}
