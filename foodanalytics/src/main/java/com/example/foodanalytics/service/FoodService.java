package com.example.foodanalytics.service;

import com.example.foodanalytics.model.FoodItem;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FoodService {

    private List<FoodItem> items = new ArrayList<>();

    public FoodService() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = getClass().getResourceAsStream("/data.json");
            if (is != null) {
                items = mapper.readValue(is, new TypeReference<List<FoodItem>>() {});
            }
        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }


    // 1) Average calories of purchased foods

    public double getAverageCaloriesOfPurchased() {
        double total = 0;
        int count = 0;

        for (FoodItem item : items) {
            if (item.getProcedence() != null &&
                    item.getProcedence().equalsIgnoreCase("purchased")) {

                total += item.getCalories();
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return total / count;

//        another way
//        return items.stream()
//                .filter(i -> "purchased".equalsIgnoreCase(i.getProcedence()))
//                .mapToDouble(FoodItem::getCalories)
//                .average()
//                .orElse(0.0);
    }

//    2) Favorite Item Under 1000
    public List<FoodItem> getTopFavoritesUnder1000() {
        List<FoodItem> favItems = new ArrayList<>();

        for (FoodItem item : items) {
            if (item.isFavorite() && item.getCalories() < 1000) {
                favItems.add(item);
            }
        }

        // Sort: highest calories first
        Collections.sort(favItems, new Comparator<FoodItem>() {
            @Override
            public int compare(FoodItem o1, FoodItem o2) {
                return Double.compare(o2.getCalories(), o1.getCalories());
            }
        });

        // if Top 3 Available then Return only top 3
        if (favItems.size() > 3) {
            return favItems.subList(0, 3);
        }

        // if not enough for top 3 whole list will go but it also sorted
        return favItems;

//        Another Way
//        return items.stream()
//                .filter(FoodItem::isFavorite)
//                .filter(i -> i.getCalories() < 1000)
//                .sorted(Comparator.comparingDouble(FoodItem::getCalories).reversed())
//                .limit(3)
//                .collect(Collectors.toList());
    }



    // 3) Top 3 protein-to-cost ratio meals

    public List<FoodItem> getTopProteinCostRatio() {
        List<FoodItem> copy = new ArrayList<>(items);

        // Remove invalid items (price 0)
        copy.removeIf(item -> item.getPrice() <= 0);

        // Sort by (protein / price)
        Collections.sort(copy, new Comparator<FoodItem>() {
            @Override
            public int compare(FoodItem a, FoodItem b) {
                double ratioA = a.getProtein() / a.getPrice();
                double ratioB = b.getProtein() / b.getPrice();
                return Double.compare(ratioB, ratioA); // descending
            }
        });

        //  Selecting Only top 3
        if (copy.size() > 3) {
            return copy.subList(0, 3);
        }

        return copy;

//            Another way
//        return items.stream()
//                .filter(i -> i.getPrice() > 0)
//                .sorted((a, b) ->
//                        Double.compare(b.getProtein() / b.getPrice(), a.getProtein() / a.getPrice()))
//                .limit(3)
//                .collect(Collectors.toList());
    }
}