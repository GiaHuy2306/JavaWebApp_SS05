package com.restaurant.session05.common;

public class Dish {
    private int dishId;
    private String dishName;
    private double price;
    private boolean isAvailable;

    public Dish(int dishId, String dishName, double price, boolean isAvailable) {
        this.dishId = dishId;
        this.dishName = dishName;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    public int getDishId() {
        return dishId;
    }

    public void setDishId(int dishId) {
        this.dishId = dishId;
    }

    public String getDishName() {
        return dishName;
    }

    public void setDishName(String dishName) {
        this.dishName = dishName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}
