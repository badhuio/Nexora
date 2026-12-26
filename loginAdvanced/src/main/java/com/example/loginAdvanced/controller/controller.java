package com.example.loginAdvanced.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class controller {
    @GetMapping("/signup")
    public String signup(){
        return "signup.html";
    }

    @GetMapping("/login")
    public String login(){
        return"login.html";
    }

    @GetMapping("/profile")
    public String profile(){ return "profile.html"; }
}