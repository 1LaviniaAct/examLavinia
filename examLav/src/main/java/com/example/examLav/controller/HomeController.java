package com.example.examLav.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class HomeController {
    public HomeController() {
        System.out.println("HomeController loaded!");
    }
    @GetMapping("/")
    public String index(){
        return "index";
    }

    @GetMapping("/home")
    public String homee(){
        return "index";
    }
}
