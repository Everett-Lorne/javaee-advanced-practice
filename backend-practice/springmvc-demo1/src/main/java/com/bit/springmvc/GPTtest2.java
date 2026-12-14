package com.bit.springmvc;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@RequestMapping("gpttest2")
public class GPTtest2 {
    @GetMapping("/list")
    public String list(
            @RequestParam(value = "page", defaultValue = "1")
            int page) {

        return "当前页：" + page;
    }
}
