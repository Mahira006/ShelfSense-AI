package com.shelfsense.backend;

import org.springframework.stereotype.Service;

@Service
public class ReorderService
{
    public double calculateReorderPoint(double dailyForecast, int leadTimeDays, double safetyStock)
    {
        if (dailyForecast < 0 || leadTimeDays < 0 || safetyStock < 0)
        {
            throw new IllegalArgumentException("Input values cannot be negative");
        }
        return (dailyForecast * leadTimeDays) + safetyStock;
    }

    public int calculateReorderQuantity(double reorderPoint, double currentStock)
    {
        if (reorderPoint < 0 || currentStock < 0)
        {
            throw new IllegalArgumentException("Stock values cannot be negative");
        }
        return (int) Math.ceil(Math.max(0, reorderPoint - currentStock));
    }
}
