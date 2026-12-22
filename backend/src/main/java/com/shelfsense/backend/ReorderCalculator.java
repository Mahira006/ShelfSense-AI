package com.shelfsense.backend;
public class ReorderCalculator
{
    public double calculateReorderPoint(double dailyForecast, int leadTimeDays, double safetyStock)
    {
        return (dailyForecast * leadTimeDays) + safetyStock;
    }

    public int calculateReorderQuantity(double reorderPoint, double currentStock)
    {
        return (int) Math.ceil(Math.max(0, reorderPoint - currentStock));
    }

    public static void main(String[] args)
    {
        ReorderCalculator calculator = new ReorderCalculator();
        double dailyForecast = 78.32;
        int leadTimeDays = 3;
        double safetyStock = 20;
        double currentStock = 50;
        double reorderPoint = calculator.calculateReorderPoint(dailyForecast, leadTimeDays, safetyStock);
        int reorderQuantity = calculator.calculateReorderQuantity(reorderPoint, currentStock);

        System.out.printf("Reorder Point: %.2f%n", reorderPoint);
        System.out.println("Reorder Quantity: " + reorderQuantity);
    }
}
