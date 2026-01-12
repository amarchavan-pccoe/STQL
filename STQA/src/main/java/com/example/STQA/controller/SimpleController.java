package com.example.STQA.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController // Marks this class as a Controller
public class SimpleController {

    @GetMapping("/greet") // Matches the 'action' in your HTML form
    public String handleButtonClick(@RequestParam String name) {
        return "Hello, " + name + "! The backend successfully processed your click.";
    }
}