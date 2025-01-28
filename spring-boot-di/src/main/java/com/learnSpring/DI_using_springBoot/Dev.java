package com.learnSpring.DI_using_springBoot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dev {


    @Autowired
    public Computer comp1;


    public void build(){
        System.out.println("building the software");
    }
}
