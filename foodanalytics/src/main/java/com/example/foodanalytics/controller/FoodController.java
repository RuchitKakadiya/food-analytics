package com.example.foodanalytics.controller;

import com.example.foodanalytics.model.FoodItem;
import com.example.foodanalytics.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/simple")
public class FoodController {

    @Autowired
    private FoodService foodServiceSimple;

    // 1) Average calories of purchased foods
    @GetMapping("/average-calories")
    public double getAverageCalories() {
        double avg = foodServiceSimple.getAverageCaloriesOfPurchased();
        // Round to 2 decimals
        return Math.round(avg * 100.0) / 100.0;
    }

    // 2) Top 3 favorite dishes under 1000 calories
    @GetMapping("/favorites")
    public List<FoodItem> getFavorites() {
        return foodServiceSimple.getTopFavoritesUnder1000();
    }

    // 3) Top 3 protein-to-cost ratio meals
    @GetMapping("/protein-cost")
    public List<FoodItem> getTopProteinCostRatio() {
        return foodServiceSimple.getTopProteinCostRatio();
    }
}
