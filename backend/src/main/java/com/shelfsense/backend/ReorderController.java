package com.shelfsense.backend;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reorder")
public class ReorderController {

    private final ReorderService reorderService;

    public ReorderController(ReorderService reorderService) {
        this.reorderService = reorderService;
    }

    @GetMapping("/calculate")
    public ReorderResponse calculateReorder(
            @RequestParam double dailyForecast,
            @RequestParam int leadTimeDays,
            @RequestParam double safetyStock,
            @RequestParam double currentStock) {

        double reorderPoint = reorderService.calculateReorderPoint(
                dailyForecast, leadTimeDays, safetyStock
        );

        int reorderQuantity = reorderService.calculateReorderQuantity(
                reorderPoint, currentStock
        );

        return new ReorderResponse(
                reorderPoint,
                reorderQuantity
        );
    }

    public record ReorderResponse(
            double reorderPoint,
            int reorderQuantity
    ) {}
}

