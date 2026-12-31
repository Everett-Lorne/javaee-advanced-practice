package com.bit.ioc.config;


import ch.qos.logback.core.hook.DefaultShutdownHook;
import com.bit.ioc.entity.UserInfo;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class BeanConfig {
    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }

    @Bean
    public DefaultShutdownHook defaultShutdownHook() {
        return new DefaultShutdownHook();
    }

    @Bean
//    @Primary
    public UserInfo userInfo() {
        return new UserInfo("zhangsan",16);
    }

    @Bean(/*name = */{"u2","userInfo2"})
    public UserInfo userInfo2() {
        return new UserInfo("lisi",17);
    }
}
