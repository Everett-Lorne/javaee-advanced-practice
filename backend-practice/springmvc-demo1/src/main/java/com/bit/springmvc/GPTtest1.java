package com.bit.springmvc;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("gpttest1")
public class GPTtest1 {

    @GetMapping("/r1")
    public String r1(HttpServletRequest request) {

        String name = request.getParameter("name");
        String token = request.getHeader("X-Token");

        return name + " " + token;
    }
}
