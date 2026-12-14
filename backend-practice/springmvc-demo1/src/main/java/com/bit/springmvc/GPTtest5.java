package com.bit.springmvc;

import org.springframework.web.bind.annotation.*;
@RestController
public class GPTtest5 {
    @PostMapping("/user/{id}")
    public String updateUser(
            @PathVariable("id") Integer userId,
            @RequestParam("operation") String operation,
            @RequestHeader("X-Token") String token,
            @RequestBody User user) {

        return userId + " "
                + operation + " "
                + token + " "
                + user.getName();
    }
}
