package com.soit.inventoryapp.service;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String Home() {
        return "redirect:/Inventory/list";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}

