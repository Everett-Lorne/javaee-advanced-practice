package com.bit.springmvc;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/request")
public class RequestController {
    //http://127.0.0.1:8080/request/r1?s1=hello
    @RequestMapping("/r1")
    public String r1(String s1) {
        return "接收到参数：" + s1;
    }

    @RequestMapping("/r2")
    public String r2(Integer age) {
        return "接收到参数：" + age;
    }

    @RequestMapping("/r3")
    public String r3(boolean flag) {
        return "接收到参数：" + flag;
    }

    @RequestMapping("/r4")
    public String r4(String name, Integer age, boolean flag) {
//        return "接收到参数：姓名[" + name + "], age[" + age + "]";
        return String.format("接收到参数：姓名[%s], age[%d]", name, age);
    }

    @RequestMapping("/r5")
//    public String r5(int age) {
    public String r5(Integer age) {
        if(age == null) {
            return "参数不能为null";
        }
        return "接收到参数：" + age;
    }

    @RequestMapping("/r6")
    public String r6(Person person) {
        return "接收到参数：" + person;
    }

    @RequestMapping("/r7")
    public String r7(@RequestParam(value = "sa", required = false) String name) {
        return "接收到参数：" + name;
    }
}
