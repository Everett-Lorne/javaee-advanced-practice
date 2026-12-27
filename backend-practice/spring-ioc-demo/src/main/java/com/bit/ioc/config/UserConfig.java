package com.bit.ioc.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Repository;

@Configuration
public class UserConfig {
    public String doConfiguration() {
        System.out.println("do configuration...");
        return "do configuration...";
    }
}
