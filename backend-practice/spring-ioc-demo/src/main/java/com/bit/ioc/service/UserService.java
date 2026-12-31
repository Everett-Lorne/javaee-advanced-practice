package com.bit.ioc.service;

import com.bit.ioc.entity.UserInfo;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
//    @Qualifier("u2")
//    @Resource(name = "userInfo")
    private UserInfo u2; // 也会按变量名称来找bean
    public void doService() {
        System.out.println(u2);
        System.out.println("do service...");
    }
}
