package com.bit.springmvc;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

@RestController

@RequestMapping("/request2")
public class Request2Controller {
    @RequestMapping("/getCookie")
    public String getCookie(HttpServletRequest request, HttpServletResponse response) {
        Cookie[] cookies = request.getCookies();
        if(cookies != null) {
            for (Cookie cookie : cookies) {
                System.out.println(cookie.getName() + "=" + cookie.getValue());
            }
        }
        return "获取cookie成功";
    }

    @RequestMapping("/getCookie2")
    public String getCookie2(@CookieValue("bit") String bit) {
        return "获取cookie成功, bit = " + bit;
    }

    @RequestMapping("/setSession")
    public String setSession(HttpServletRequest request, @RequestParam("name") String name) {
        //设置session
        HttpSession session = request.getSession();
        session.setAttribute("name", name);
        session.setAttribute("age", 18);
        session.setAttribute("userInfo", new Person("zhang", 18, 1));

        return "设置session成功";
    }

    @RequestMapping("/getSession")
    public String getSession(HttpServletRequest request) {
        //获取session
        HttpSession session = request.getSession(false);
        if(session != null){
            System.out.println(session.getAttribute("name"));
            System.out.println(session.getAttribute("age"));
            System.out.println(session.getAttribute("userInfo"));
            return "获取session成功" + session.getAttribute("name");
        }
        return "获取session失败";
    }

    @RequestMapping("/getSession2")
                                //不是获取请求参数，而是从session中取得name属性，默认必须得获取成功
    public String getSession2(@SessionAttribute(value = "name",required = false) String name) {
        //获取session
//        @SessionAttribute("name") String name2 = "abc";
        if(name == null) return "获取session失败";
        return "获取session成功, name = " + name;
    }

    @RequestMapping("/getSession3")
    public String getSession3(HttpSession session) {
        //=> HttpSession session = request.getSession(true);
        return "获取session成功, name = " + session.getAttribute("name");
    }

    @RequestMapping("getHeader")
    public String getHeader(HttpServletRequest request) {
        String userAgent = request.getHeader("User-Agent");
        return "userAgent：" + userAgent;
    }

    @RequestMapping("getHeader2")
    public String getHeader2(@RequestHeader("User-Agent") String userAgent) {
        return "userAgent：" + userAgent;
    }

}
