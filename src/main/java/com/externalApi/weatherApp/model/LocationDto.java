package com.externalApi.weatherApp.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class LocationDto {
	private String name; // This will hold your cityName
    private long localtime_epoch; // Maps to timestamp
}
