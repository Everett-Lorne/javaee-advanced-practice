package com.bit.springmvc;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calc")
public class CalcController {
    @RequestMapping("/sum")
    public String sum(Integer sum1, Integer sum2) {
        if(sum1 == null || sum2 == null) {
            return "参数不合法";
        }
        Integer sum = sum1 + sum2;
        return "计算机计算结果：" + sum;
    }
}
