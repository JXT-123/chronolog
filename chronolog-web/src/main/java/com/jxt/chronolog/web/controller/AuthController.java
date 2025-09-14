package com.jxt.chronolog.web.controller;


import com.jxt.chronolog.common.model.Result;
import com.jxt.chronolog.service.service.UserService;
import com.jxt.chronolog.web.dto.RegisterDTO;
import com.jxt.chronolog.web.dto.UserLoginDTO;
import com.jxt.chronolog.web.vo.LoginResponseVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
     * @param registerDTO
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

        String token = userService.login(userLoginDTO.getUsername(),userLoginDTO.getPassword());

        return Result.success(new LoginResponseVO(token,"Bearer ",3600000));

    }


}
