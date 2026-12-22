package com.shelfsense.backend;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.util.Map;

@Service
public class PythonForecastClient {

    private final RestClient restClient;

    public PythonForecastClient(
            @Value("${ml.service.base-url:http://localhost:8000}")
            String baseUrl) {

        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }


    public ForecastResponse getForecast(ForecastRequest request) {

        Map<String, Object> payload = Map.of(
                "product_name", request.productName(),
                "daily_demand_history", request.dailyDemandHistory(),
                "forecast_date", request.forecastDate().toString()
        );

        try {
            String json = new com.fasterxml.jackson.databind.ObjectMapper()
                    .writeValueAsString(payload);

            System.out.println("Sending JSON to Python:");
            System.out.println(json);

            return restClient.post()
                    .uri("/forecast")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(json)
                    .retrieve()
                    .body(ForecastResponse.class);

        } catch (com.fasterxml.jackson.core.JsonProcessingException e) {
            throw new RuntimeException("Failed to create forecast JSON", e);
        }
    }


    public record ForecastRequest(
            @com.fasterxml.jackson.annotation.JsonProperty("product_name")
            String productName,

            @com.fasterxml.jackson.annotation.JsonProperty("daily_demand_history")
            java.util.List<Double> dailyDemandHistory,

            @com.fasterxml.jackson.annotation.JsonProperty("forecast_date")
            java.time.LocalDate forecastDate
    ) {}

    public record ForecastResponse(
            @com.fasterxml.jackson.annotation.JsonProperty("product_name")
            String productName,

            @com.fasterxml.jackson.annotation.JsonProperty("forecast_date")
            java.time.LocalDate forecastDate,

            @com.fasterxml.jackson.annotation.JsonProperty("predicted_daily_demand")
            double predictedDailyDemand,

            String unit
    ) {}
}

