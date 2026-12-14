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

    @GetMapping("/test1")
    public String getPushToGit(){
        return "App is working";
    }
    
    @GetMapping("/test2")
    public String getPushToGit2(){
        return "Latest End Point";
    }

        @GetMapping("/test3")
    public String getPushToGit4(){
        return "test 3";
    }

    @GetMapping("/test4")
    public String getPushToGit5(){
        return "test 5-pulling log";
    }
    
    @GetMapping("/test5")
    public String getPushToGit6(){
        return "test 6-pulling log";
    }
    

}
