package com.telusko.spring_boot_web.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController                             // its our second controller
public class LoginController {

    @RequestMapping("/login")
    public String loginMsg(){
        return "hey, u logined successfully";
    }
}
