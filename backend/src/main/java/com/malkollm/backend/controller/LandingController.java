package com.malkollm.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public")
public class LandingController {

    @GetMapping("/info")
    public String getCompanyInfo() {
        return "Добро пожаловать в салон красоты 'Лотос'. Мы предлагаем широкий спектр услуг по уходу за телом и волосами.";
    }
}