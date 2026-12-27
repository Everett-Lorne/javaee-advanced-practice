package com.bit.ioc.component;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
public class UserComponent {
    public String doComponent() {
        System.out.println("do Component...");
        return "do component...";
    }
}
