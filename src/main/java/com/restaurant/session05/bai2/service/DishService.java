package com.restaurant.session05.bai2.service;

import com.restaurant.session05.common.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DishService {
    private static final List<Dish> list = new ArrayList<>();

    static {
        list.add(new Dish(1, "Phở bò", 50000, true));
        list.add(new Dish(2, "Bún chả", 30000, false));
        list.add(new Dish(3, "Cơm rang", 35000, true));
    }
    public List<Dish> getAllDishes() {
        return list;
    }
}
