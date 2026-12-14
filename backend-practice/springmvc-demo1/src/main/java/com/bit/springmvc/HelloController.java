package com.bit.springmvc;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello")
public class HelloController {
    /**
     * 仅支持get
     * @return
     */
//    @RequestMapping(value = "/hello1", method = RequestMethod.GET)
    @GetMapping("hello1")
    public String hello1() {
        return "hello, spring mvc111";
    }

    /**
     * 支持get&post
     * @return
     */
    @RequestMapping(value = "hello2", method = {RequestMethod.GET, RequestMethod.POST})
    public String hello2() {
        return "hello, spring mvc222";
    }

    @PostMapping("/hello3")
    public String hello3() {
        return "hello springmvc333";
    }

    @GetMapping("/user/{id}")
    public String getUser(@PathVariable("id") Integer id2) {
//        System.out.println(id);
        return "用户编号：" + id2;
    }
}
