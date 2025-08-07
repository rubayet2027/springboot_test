package com.test.test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Developer {
    @Autowired
    private Laptop laptop;
    public void build(){
        laptop.compile();
        System.out.println("I am Building an App");
    }
}
