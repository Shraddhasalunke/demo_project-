package com.shraddha.Demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping
public class EolFeatureController {

    @GetMapping("/HellWorld")
    public String HelloWorld(){
        return "Hello World";
    }
}
