package com.example.greeting;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/greeting")
public class GreetingController {

    @Value("${greeting.service.greeting}")
    private String greeting;

    @GetMapping("/{name}")
    public String greeting(@PathVariable String name) {
        return greeting + ", " + name + "!!";
    }

    @PostMapping
    public String greetingPost(@RequestBody Person person) {
        return greeting + ", " + person.getName() + "!!";
    }
}