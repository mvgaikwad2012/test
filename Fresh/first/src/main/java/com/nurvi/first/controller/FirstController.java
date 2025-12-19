package com.nurvi.first.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/nurvi")
public class FirstController {
    @GetMapping("/hello")
    public String helloNuri(){
        return "Hello Nurvi";
    }
}
