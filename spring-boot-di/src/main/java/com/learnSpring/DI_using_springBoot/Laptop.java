package com.learnSpring.DI_using_springBoot;

import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer {

    @Override
    public void compile(){
        System.out.println("compiled with error 404");
    }
}
