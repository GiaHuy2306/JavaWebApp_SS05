package com.restaurant.session05.bai5.controller;

import com.restaurant.session05.bai5.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SmartOrderController {

    @Autowired
    private OrderService service;

    @GetMapping("/bai5/order")
    public String showOrder(Model model) {

        var order = service.getCurrentOrder();

        if (order == null || order.getItems().isEmpty()) {
            model.addAttribute("error", "Chưa có món nào được chọn!");
            return "order";
        }

        model.addAttribute("order", order);
        return "order";
    }
}