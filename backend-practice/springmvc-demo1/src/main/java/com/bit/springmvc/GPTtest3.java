package com.bit.springmvc;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GPTtest3 {
    @RequestMapping("/test3")
    //传age= 或者等价的age="" => 返回400，因为需要的是int或者Integer类型 而传字符串类型，客户端传参不符合后端要求传int 客户端传参错误bad quest
    //不传参数 => 返回400，客户端传参不符合后端要求需要有参数
    public String test3( @RequestParam(value = "age", required = true) int age) {
        return "" + age;
    }
}
