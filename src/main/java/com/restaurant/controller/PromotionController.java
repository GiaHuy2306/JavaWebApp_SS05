package com.restaurant.controller;

import com.restaurant.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class PromotionController {

    @GetMapping("/promotions")
    public String showPromotions(ModelMap model) {
        // Khởi tạo Mock Data
        List<Dish> dishes = Arrays.asList(
                new Dish(1, "Tôm Hùm Nướng Bơ Tỏi", 1500000, 25), // Giảm > 20% (HOT DEAL)
                new Dish(2, "Salad Cá Hồi", 250000, 10),          // Giảm < 20%
                new Dish(3, "Bò Wagyu Áp Chảo", 2000000, 30)      // Giảm > 20% (HOT DEAL)
        );

        // List<Dish> dishes = new ArrayList<>();

        model.addAttribute("dishes", dishes);
        return "promotion-list";
    }
}
