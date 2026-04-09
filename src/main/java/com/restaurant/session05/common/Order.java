package com.restaurant.session05.common;

import java.util.List;

public class Order {
    private List<Dish> items;
    private double totalPrice;

    public Order(List<Dish> items, double totalPrice) {
        this.items = items;
        this.totalPrice = totalPrice;
    }

    public List<Dish> getItems() {
        return items;
    }

    public double getTotalPrice() {
        return totalPrice;
    }
}
