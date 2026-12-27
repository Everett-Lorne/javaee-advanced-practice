package com.bit.ioc.service;

import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    public String doService() {
        return "do service...";
    }
}
