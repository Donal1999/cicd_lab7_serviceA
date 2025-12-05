package com.example.cicd_lab7_servicea;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class serviceAController {

    @GetMapping("api/greet/{name}")
    public String serviceAgreet(@PathVariable String name){
        return "Hello "+name + " from service A!";
    }
}
