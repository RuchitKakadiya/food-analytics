package com.example.foodanalytics.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class FoodItem {

    private int id;

    @JsonProperty("user_id")
    private String userId;

    private String age;

    @JsonProperty("user_weight")
    private String userWeight;

    private String name;
    private double price;
    private double weight;
    private double calories;
    private double fat;
    private double carbs;
    private double protein;

    @JsonProperty("time_consumed")
    private String timeConsumed;

    @JsonProperty("date_consumed")
    private String dateConsumed;

    private String type;
    private boolean favorite;
    private String procedence;

    // ------- Getters & Setters -------- //
    // By using Lombok, getter setter can be created automatically

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getUserWeight() {
        return userWeight;
    }

    public void setUserWeight(String userWeight) {
        this.userWeight = userWeight;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    public double getFat() {
        return fat;
    }

    public void setFat(double fat) {
        this.fat = fat;
    }

    public double getCarbs() {
        return carbs;
    }

    public void setCarbs(double carbs) {
        this.carbs = carbs;
    }

    public double getProtein() {
        return protein;
    }

    public void setProtein(double protein) {
        this.protein = protein;
    }

    public String getTimeConsumed() {
        return timeConsumed;
    }

    public void setTimeConsumed(String timeConsumed) {
        this.timeConsumed = timeConsumed;
    }

    public String getDateConsumed() {
        return dateConsumed;
    }

    public void setDateConsumed(String dateConsumed) {
        this.dateConsumed = dateConsumed;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }

    public String getProcedence() {
        return procedence;
    }

    public void setProcedence(String procedence) {
        this.procedence = procedence;
    }
}
