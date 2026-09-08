package com.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.library.service.*;
@RestController 
public class HelloController {
    @Autowired // Autowired means it is used for Dependency Injection. Spring
    //Framework automatically manages it for u. You dont have to create like a new object instation.
    public HelloService helloService;

    @GetMapping("/home")
    public String getHello() {
        return "Hello";
    }

}
