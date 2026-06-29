package com.aayush.myFirstApp;

import org.springframework.stereotype.Component;

@Component

public class Desktop implements Computer{

    @Override
    public void compile() {
        System.out.println("compiling 404 bugs through computer");
    }
}
