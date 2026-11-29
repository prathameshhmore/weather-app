package com.externalApi.weatherApp.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class CurrentWeatherDto {
	@JsonProperty("temp_c")
    private double temp;
    
    private int humidity;
    
    @JsonProperty("pressure_mb")
    private double pressure;
    
    @JsonProperty("uv")
    private double uvIndex;
    
    @JsonProperty("condition")
    private ConditionDto condition; // Nested object
    
    @JsonProperty("air_quality")
    private AirQuality airQuality;
}
