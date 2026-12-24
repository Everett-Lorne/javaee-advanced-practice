package com.bit.springmvc;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

//@RestController //返回数据
@Controller //返回页面
@RequestMapping("/reponse")
public class ReponseController {
    @RequestMapping("/returnPage")
    public String returnPage() {
        List<Integer> list = List.of(1,2,3);
        return "/index.html";
    }

    @ResponseBody
    @RequestMapping("/returnHtml")
    public String returnHtml() {
        List<Integer> list = List.of(1,2,3);
        //spring自动识别设置：test/html
        return "<h1>我是一级标题</h1>";
    }

    @ResponseBody
    @RequestMapping("/returnJson")
    public Person returnJson() {
        //对象自动识别为application/json
        return new Person("zhangsan",18,1);
    }

    @ResponseBody
    @RequestMapping("/returnMap")
    public Map<String, String> returnMap() {
        Map<String,String> map = new HashMap<>();
        map.put("id","1");
        map.put("name","zhangsan");
        return map;
    }

    @ResponseBody
    @RequestMapping("/setStatus")
    public String setStatus(HttpServletResponse response) {
//        HttpServletResponse response = new HttpServletResponse();
        response.setStatus(400);
        return "设置状态码成功";
    }

    @ResponseBody
    @RequestMapping("/setContentType")
    public String setContentType() {
        return "{\"OK\":1}";
    }

    @ResponseBody
    @RequestMapping(value = "/setContentType2", produces = "application/json")
    public String setContentType2() {
        return "{\"OK\":1}";
    }

    @ResponseBody
    @RequestMapping("/setHeader")
    public String setHeader(HttpServletResponse response) {
        response.setHeader("My-Header","myHeader");
        return "设置状态码成功";
    }
}


