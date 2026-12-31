package com.bit.ioc.component;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
public class UserComponent {
//    @Bean
    public String doComponent() {
        System.out.println("do Component...");
        return "do component...";
    }
}
