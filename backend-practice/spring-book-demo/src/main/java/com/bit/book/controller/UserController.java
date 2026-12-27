package com.bit.book.controller;

import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    @RequestMapping("/login")
    public boolean login(String name, String password) {
        System.out.println(String.format("name: %s, password: %s", name, password));
        //1. 参数校验
        if(!StringUtils.hasLength(name) || !StringUtils.hasLength(password)) {
            return false;
        }

        //2. 判断账号和密码是否正确
        //TODO 数据库操作

        //3. 响应
        if("admin".equals(name) && "admin".equals(password)) {
            return true;
        }
        return false;
    }
}
