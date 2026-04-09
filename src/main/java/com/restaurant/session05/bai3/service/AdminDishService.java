package com.restaurant.session05.bai3.service;

import com.restaurant.session05.bai2.service.DishService;
import com.restaurant.session05.common.Dish;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminDishService {
    @Autowired
    private DishService service;

    public Dish findById(int id) {
        List<Dish> list = service.getAllDishes();
            return list.stream().filter(d -> d.getDishId() == id).findFirst().orElse(null);
    }
}
