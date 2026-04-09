package com.restaurant.session05.bai2.controller;

import com.restaurant.session05.bai2.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/bai2/dishes")
public class DishController {

    @Autowired
    private DishService dishService;

    @GetMapping
    public String dishList(Model model) {
        model.addAttribute("dishList", dishService.getAllDishes());
        return "dish-list";
    }
}
