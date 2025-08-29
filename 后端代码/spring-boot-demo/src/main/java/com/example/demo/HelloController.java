package com.example.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class HelloController {
    @RequestMapping("/word")
    public String heloo(){
        System.out.println("hello ,Spring boot!");
        return "hello ,Spring boot!";
    }
}
