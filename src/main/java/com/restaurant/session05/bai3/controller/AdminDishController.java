package com.restaurant.session05.bai3.controller;

import com.restaurant.session05.bai3.service.AdminDishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AdminDishController {

    @Autowired
    private AdminDishService service;

    @GetMapping("/bai3/edit/{id}")
    public String showEditForm(@PathVariable ("id") int id, Model model) {

        var dish = service.findById(id);

        if (dish == null) {
            model.addAttribute("error", "Lỗi không tìm thấy món ăn với ID này");
            return "redirect:/bai2/dishes";
        }

        model.addAttribute("dish", dish);
        return "edit-dish";
    }
}
