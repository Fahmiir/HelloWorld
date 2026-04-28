package com.example.Hello.World.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {

    @GetMapping("/")
    public String bello(){
        return "Hello World Spring Boot";
    }

}
