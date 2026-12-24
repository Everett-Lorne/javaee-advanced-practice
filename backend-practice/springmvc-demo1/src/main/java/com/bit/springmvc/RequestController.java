package com.bit.springmvc;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/request")
public class RequestController {
    //http://127.0.0.1:8080/request/r1?s1=hello
    @RequestMapping("/r1")
    public String r1(String s1) {
        return "接收到参数：" + s1;
    }

    @RequestMapping("/r2")
    public String r2(Integer age, HttpServletRequest request) {
        String age1 = request.getParameter("age");
        Integer age2 = Integer.valueOf(age1);
//        return age2;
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

    @RequestMapping("/r8")
    public String r8(@RequestParam("array") String[] array) {
        return "接收到参数：" + /*array.toString*/ Arrays.toString(array);
    }

    @RequestMapping("/r9")
    public String r9(@RequestParam("list") ArrayList<Integer> list) {
        return "接收到参数：" + list /*list.toString*/;
    }
    @RequestMapping("/r10")
    public String r10(@RequestParam List<String> list) {
        return "接收到参数：" + list.toString();
    }

    @RequestMapping("/r11")
    public String r11(@RequestBody Person person) {
        return "接收到参数：" + person;
    }

    @RequestMapping("/{articleId}")
    public String r12(@PathVariable(value = "articleId",required = false) Integer id) {
        return "接收到参数：" + id;
    }

    @RequestMapping("/{type}/{articleId}")
    public String r13(@PathVariable(value = "articleId") Integer id, @PathVariable("type") String type) {
        return "接收到参数：" + id + type;
    }

    @RequestMapping("/r14")
    public String r14(MultipartFile file) throws IOException {
        String name = file.getName();
        System.out.println(name);
        String originalFilename = file.getOriginalFilename();
        System.out.println(originalFilename);
        System.out.println(file.getContentType());

        //文件上传，转至
        file.transferTo(new File("D:\\Code\\" + originalFilename));
        file.transferTo(new File("D:\\Code", originalFilename));
        return "接收到文件：" + name + originalFilename;
    }

}
