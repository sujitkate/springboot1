package com.test.demo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/get")
public class HomeController {
    
    @GetMapping
    public String getFun(){
        return "App is working";
    }
}
