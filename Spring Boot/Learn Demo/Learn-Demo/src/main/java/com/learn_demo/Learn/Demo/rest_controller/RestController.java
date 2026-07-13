package com.learn_demo.Learn.Demo.rest_controller;

import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.web.bind.annotation.RestController
public class RestController {
    @GetMapping("/")

    public String say_hi(){
        return "Hallo Mohammad";
    }
}
