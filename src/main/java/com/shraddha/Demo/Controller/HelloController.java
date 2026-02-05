package com.shraddha.Demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello API Working Successfully";
    }
    @GetMapping("/HellWorld")
    public String HelloWorld(){
        return "Hello World";
    }
}
