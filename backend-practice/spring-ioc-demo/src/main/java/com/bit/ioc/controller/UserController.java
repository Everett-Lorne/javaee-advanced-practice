package com.bit.ioc.controller;

import org.springframework.stereotype.Controller;

@Controller
public class UserController {
    public String sayHello() {
        return "hello";
    }
}
