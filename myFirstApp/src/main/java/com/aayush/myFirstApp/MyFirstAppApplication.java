package com.aayush.myFirstApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MyFirstAppApplication {

    public static void main(String[] args) {

        //so basically the SpringApplication.run is creating a ioc container and it is of type application context so
        //we are using that ioc object to get the other object that is created by the spring framework like of laptop
        // dev

        ApplicationContext context =  SpringApplication.run(MyFirstAppApplication.class, args);


        Dev obj = context.getBean(Dev.class);

        obj.build();
    }


}
