package com.externalApi.weatherApp.model;

import java.util.Map;

//import java.util.Map;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;


import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true) // This prevents errors if fields are missing
public class WeatherResponseDto {
	// Maps to the "location" object in JSON
    /*@JsonProperty("location")
    private LocationDto location;

    // Maps to the "current" object in JSON
    @JsonProperty("current")
    private CurrentWeatherDto current;*/
	
	private Map<String, Object> location;
    private Map<String, Object> current;
}
