
package com.shelfsense.backend;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SmartInventoryService {

    private final PythonForecastClient forecastClient;
    private final ReorderService reorderService;

    public SmartInventoryService(
            PythonForecastClient forecastClient,
            ReorderService reorderService) {

        this.forecastClient = forecastClient;
        this.reorderService = reorderService;
    }

    public InventoryRecommendation getRecommendation(
            String productName,
            List<Double> demandHistory,
            LocalDate forecastDate,
            int leadTimeDays,
            double safetyStock,
            double currentStock) {

        var request = new PythonForecastClient.ForecastRequest(
                productName,
                demandHistory,
                forecastDate
        );

        var forecast = forecastClient.getForecast(request);

        double dailyForecast = forecast.predictedDailyDemand();

        double reorderPoint = reorderService.calculateReorderPoint(
                dailyForecast,
                leadTimeDays,
                safetyStock
        );

        int reorderQuantity = reorderService.calculateReorderQuantity(
                reorderPoint,
                currentStock
        );

        return new InventoryRecommendation(
                productName,
                dailyForecast,
                reorderPoint,
                reorderQuantity
        );
    }

    public record InventoryRecommendation(
            String productName,
            double predictedDailyDemand,
            double reorderPoint,
            int recommendedReorderQuantity
    ) {}
}
