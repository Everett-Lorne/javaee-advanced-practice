package com.bit.springmvc;

import org.springframework.web.bind.annotation.*;

@RestController

//    @GetMapping("/request")
    @RequestMapping("/request")
    public class GPTtest6 {

        @GetMapping("/test")
        public String test(
                //?age="" 传了长度为0的字符串，预期是Integer，bad quest不会进方法里面来
                @RequestParam(value = "age", required = false)
                Integer age) {
            //?age= 等于没有传参数，框架内部获取类 获取到null 被赋值为null 进到方法里面
            if (age == null) {
                return "接收到 Java null";
            }

            return "age = " + age;
        }
    }
