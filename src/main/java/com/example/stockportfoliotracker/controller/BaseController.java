package com.example.stockportfoliotracker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/")
class BaseController {
    @GetMapping()
    public String get() {
        return "Hello, world!";
    }
}
