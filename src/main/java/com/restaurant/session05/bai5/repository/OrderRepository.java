package com.restaurant.session05.bai5.repository;


import com.restaurant.session05.common.Dish;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderRepository {

    public List<Dish> getMockOrder() {
        return List.of(
                new Dish(1, "Phở bò", 50000, true),
                new Dish(2, "Bún chả", 30000, true)
        );
    }
}