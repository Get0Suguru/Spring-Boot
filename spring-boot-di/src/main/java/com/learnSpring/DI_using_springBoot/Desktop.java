package com.learnSpring.DI_using_springBoot;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Desktop implements Computer{
    public void compile(){
        System.out.println("compiled with error 404 but faster");

    }
}
