package com.restaurant.session05.bai5.service;

import com.restaurant.session05.bai5.repository.OrderRepository;
import com.restaurant.session05.common.Dish;
import com.restaurant.session05.common.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repository;

    public Order getCurrentOrder() {
        List<Dish> items = repository.getMockOrder();

        double total = items.stream()
                .mapToDouble(Dish::getPrice)
                .sum();

        return new Order(items, total);
    }
}