package com.bit.springmvc;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Test1 {
    @RequestMapping("/hello")
    public static String main(String[] args) {
        return "Test1";
    }
}
