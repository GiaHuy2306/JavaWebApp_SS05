package com.restaurant.session05.bai4.controller;

import com.restaurant.session05.bai2.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class DishDetailController {

    @Autowired
    private DishService dishService;

    @GetMapping("/bai4/dish/{id}")
    public String showDetail(@PathVariable("id") int id, Model model) {

        var dish = dishService.getAllDishes()
                .stream()
                .filter(d -> d.getDishId() == id)
                .findFirst()
                .orElse(null);

        if (dish == null) {
            model.addAttribute("error", "Không tìm thấy món ăn!");
            return "redirect:/bai2/dishes";
        }

        model.addAttribute("dish", dish);
        return "dish-detail";
    }
}
