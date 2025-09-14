package com.jxt.chronolog.web.vo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description: 用户登录响应VO
 * @author: JXT
 * @date: 2025-09-11 20:44
 * @version: 1.0
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseVO {

    private String accessToken;

    private String refreshToken;

    private String tokenType;

    private long expiresIn;
}
