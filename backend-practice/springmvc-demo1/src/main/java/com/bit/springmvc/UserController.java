package com.bit.springmvc;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    @RequestMapping("/login")
    public boolean login(String userName, String password, HttpSession session) {
        //参数校验
        if(!StringUtils.hasLength(userName) || !StringUtils.hasLength(password)) return false;

        //判断账号和密码是否正确
        //TODO 数据库校验
        if("admin".equals(userName) && "admin".equals(password)) {
            session.setAttribute("userName", userName);
            return true;
        }

        return false;
    }

    @RequestMapping("/getLoginUser")
    public String getLoginUser(HttpSession session, HttpServletRequest request) {
        System.out.println("客户端携带的ID："
                + request.getRequestedSessionId());

        System.out.println("客户端携带的ID是否有效："
                + request.isRequestedSessionIdValid());

        System.out.println("当前Session的ID："
                + session.getId());

        System.out.println("Session创建时间："
                + session.getCreationTime());

        System.out.println("Session是否为新会话："
                + session.isNew());

        String userName = (String) session.getAttribute("userName");
        return userName==null ? "无登录" : userName;
    }
}
