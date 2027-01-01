package com.bit.ioc.entity;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;

@Data
@Configuration
@ConfigurationProperties(prefix = "dbtypes")
public class DataTypes {
    private List<String> name;
    private Map<String, String> map;
    private UserInfo userInfo;
}
