package com.bit.ioc.controller;

import com.bit.ioc.entity.DataSourceProperties;
import com.bit.ioc.entity.DataTypes;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping("/yml")
public class ReadYmlController {

    @Value("${server.netty.validate-headers}")
    private Boolean validateHeaders;
    @Value("${server.port}")
    private Integer serverPort;
    @Value("${spring.datasource.url}")
    private String url;

    @Value("${String.value1}")
    private String str1;
    @Value("${String.value2}")
    private String str2;
    @Value("${String.value3}")
    private String str3;

    @Autowired
    private DataSourceProperties dataSourceProperties;


    @Autowired
    private DataTypes dataTypes;


    @PostConstruct
    public void read2() {
        String a = null;
        System.out.println("================从配置项中获取配置内容====================");
        System.out.println("serverPort:" + serverPort);
        System.out.println("validateHeaders" + validateHeaders);
        System.out.println("url:" + url);
        System.out.println(str1);
        System.out.println(str2);
        System.out.println(str3);
        System.out.println("===============================");
        System.out.println("dataSourceProperties：" + dataSourceProperties);
        System.out.println("dataTypes:" + dataTypes);
    }

}
