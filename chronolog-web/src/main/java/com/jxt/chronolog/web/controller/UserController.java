package com.jxt.chronolog.web.controller;


import com.jxt.chronolog.common.model.Result;
import com.jxt.chronolog.service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @description: 用户控制器
 * @author: JXT
 * @date: 2025-09-11 17:56
 * @version: 1.0
 */

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/logout")
    public Result<String> logout(){

        return Result.success(userService.logout());
    }

}
