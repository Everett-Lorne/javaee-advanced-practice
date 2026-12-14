package com.bit.springmvc;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GPTtest4 {
    @PostMapping("/user")
    /**
     * {
     *     "name": "zhangsan",
     *     "age": "null"
     * }
     * age参数传错，报的是客户端错误吗？
     * 居然不报错，Jackson去解析body里面的JSON数据时，"null"赋给Integer时，应该把"null"正确识别成null空引用了，
     * 而不是机械识别为"null"字符串 传给Integer而报错
     */
    public String create(@RequestBody User user) {
        return "年龄：" + user.getAge();
    }
}
