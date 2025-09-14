package com.jxt.chronolog.web.controller;


import com.jxt.chronolog.common.model.Result;
import com.jxt.chronolog.service.service.UserService;
import com.jxt.chronolog.web.dto.RegisterDTO;
import com.jxt.chronolog.web.dto.UserLoginDTO;
import com.jxt.chronolog.web.vo.LoginResponseVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * @description: 认证控制器
 * @author: JXT
 * @date: 2025-09-11 17:57
 * @version: 1.0
 */

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    /**
     * 注册接口
     * @param registerDTO 注册DTO
     * @return Result
     */
    @PostMapping("/register")
    public Result<String> register(@RequestBody RegisterDTO registerDTO) {

        return Result.success(userService.register(
                registerDTO.getUsername(),
                registerDTO.getPassword(),
                registerDTO.getEmail()
        ));


    }

    @PostMapping("/login")
    public Result<LoginResponseVO> login(@RequestBody UserLoginDTO userLoginDTO){

        Map<String,String> tokens = userService.login(userLoginDTO.getUsername(),userLoginDTO.getPassword());

        return Result.success(new LoginResponseVO(
                tokens.get("accessToken"),
                tokens.get("refreshToken"),
                "Bearer ",
                54000));

    }

    @PostMapping("/refresh")
    public Result<LoginResponseVO> refresh(@CookieValue("refreshToken") String refreshToken){

        Map<String,String> tokens = userService.refreshToken(refreshToken);

        return Result.success(new LoginResponseVO(
                tokens.get("newAccessToken"),
                tokens.get("newRefreshToken"),
                "Bearer ",
                54000));
    }


}
