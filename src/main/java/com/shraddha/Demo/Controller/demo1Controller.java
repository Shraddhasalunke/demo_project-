package com.shraddha.Demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class demo1Controller {
    @GetMapping("/HellWorld")
    public String HelloWorld(){
        return "Hello World";
    }
}
