package com.externalApi.weatherApp.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class ConditionDto {
	@JsonProperty("text")
    private String weatherCondition;
}
