package com.jxt.chronolog.web.controller;


import com.jxt.chronolog.service.service.UserService;
import com.jxt.chronolog.domain.entity.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @description: 测试控制器类
 * @author: JXT
 * @date: 2025-09-11 12:58
 * @version: 1.0
 */
@Slf4j
@RestController
@RequestMapping("/test")
public class TestController {

    @Autowired
    private UserService userService;

    @GetMapping("/hello")
    @PreAuthorize("hasAuthority('system:user:edit')")
    public ResponseEntity<String> test(){
        return ResponseEntity.ok("HELLO WORLD");
    }

    @GetMapping("/{name}")
    @PreAuthorize("hasAuthority('system:user:query')")
    public User test(@PathVariable("name") String name){
        return userService.getUserByName(name);
    }

}
