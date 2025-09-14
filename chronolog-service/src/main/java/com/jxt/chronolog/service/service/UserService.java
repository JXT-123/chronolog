package com.jxt.chronolog.service.service;


import com.jxt.chronolog.domain.entity.User;

import java.util.Map;

/**
 * @description: 用户服务接口
 * @author: JXT
 * @date: 2025-09-11 13:52
 * @version: 1.0
 */

public interface UserService {

    User getUserByName(String name);

    String register(String username,String password,String email);

    Map<String,String> login(String username, String password);

    String logout(String refreshToken);

    Map<String, String> refreshToken(String refreshToken);
}
