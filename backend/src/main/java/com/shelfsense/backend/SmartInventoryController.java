package com.shelfsense.backend;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class SmartInventoryController {

    private final SmartInventoryService inventoryService;

    public SmartInventoryController(
            SmartInventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/recommendation")
    public SmartInventoryService.InventoryRecommendation
    getRecommendation(@RequestBody InventoryRequest request) {

        if (request.productName() == null ||
                request.productName().isBlank()) {
            throw new IllegalArgumentException("Product name is required");
        }

        if (request.demandHistory() == null ||
                request.demandHistory().size() != 28) {
            throw new IllegalArgumentException(
                    "Exactly 28 days of demand history is required");
        }

        if (request.demandHistory().stream()
                .anyMatch(value -> value == null ||
                        !Double.isFinite(value) || value < 0)) {
            throw new IllegalArgumentException(
                    "Demand history must contain valid non-negative values");
        }

        if (request.forecastDate() == null ||
                request.leadTimeDays() <= 0 ||
                !Double.isFinite(request.safetyStock()) ||
                !Double.isFinite(request.currentStock()) ||
                request.safetyStock() < 0 ||
                request.currentStock() < 0) {
            throw new IllegalArgumentException("Invalid inventory inputs");
        }

        return inventoryService.getRecommendation(
                request.productName(),
                request.demandHistory(),
                request.forecastDate(),
                request.leadTimeDays(),
                request.safetyStock(),
                request.currentStock()
        );
    }

    public record InventoryRequest(
            String productName,
            List<Double> demandHistory,
            LocalDate forecastDate,
            int leadTimeDays,
            double safetyStock,
            double currentStock
    ) {}
}
