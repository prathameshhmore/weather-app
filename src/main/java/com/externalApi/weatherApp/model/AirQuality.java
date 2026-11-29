package com.externalApi.weatherApp.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class AirQuality {
	@JsonProperty("pm2_5") // Note: The key in JSON is usually pm2_5
    private double pm25;
    private double co;
}
