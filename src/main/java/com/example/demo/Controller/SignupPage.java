package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SignupPage {
    
    @GetMapping("/signup")
    public String signup() {
        return "SignupPage";
    }
}
