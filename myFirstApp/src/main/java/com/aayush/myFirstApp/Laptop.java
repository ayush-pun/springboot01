package com.aayush.myFirstApp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary //in case of confusion the computer will prefer laptop
public class Laptop implements Computer{

    @Override

    public void compile() {
        System.out.println("compiling with 404 bug ");
    }
}
