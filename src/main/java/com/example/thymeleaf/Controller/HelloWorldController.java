package com.example.thymeleaf.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloWorldController {

    @GetMapping("/hello")
    public String helloworld(Model model){
        model.addAttribute("message", "hello-world");
        return "hello-world";
    }
}