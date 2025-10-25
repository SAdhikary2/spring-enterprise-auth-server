package com.sukalyan.security.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class welcomeController {

    @GetMapping("/")
    public String Welcome (){
        return "Welcome to new project ";
    }

}
