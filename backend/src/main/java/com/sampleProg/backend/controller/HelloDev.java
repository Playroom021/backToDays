package com.sampleProg.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HelloDev {
    @GetMapping("/hello")
    public String sayHello () {
        return "hello developer ";

    }

}
