package com.jxt.chronolog.service.impl;


import com.jxt.chronolog.common.constant.StatusConstant;
import com.jxt.chronolog.common.enums.ResultStatus;
import com.jxt.chronolog.common.exception.UserAuthenticationException;
import com.jxt.chronolog.common.exception.UserException;
import com.jxt.chronolog.common.utils.JwtUtil;
import com.jxt.chronolog.common.utils.RedisUtil;
import com.jxt.chronolog.domain.entity.SecurityUser;
import com.jxt.chronolog.domain.entity.User;
import com.jxt.chronolog.domain.mapper.UserMapper;
import com.jxt.chronolog.service.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static com.jxt.chronolog.common.constant.PrefixConstant.AUTH_USER_KEY_PREFIX;
import static com.jxt.chronolog.common.constant.PrefixConstant.REFRESH_TOKEN_KEY_PREFIX;

/**
 * @description: 用户服务接口实现类
 * @author: JXT
 * @date: 2025-09-11 13:52
 * @version: 1.0
 */
@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private RedisUtil redisUtil;

    @Override
    public User getUserByName(String name) {
        return userMapper.selectByName(name);
    }

    @Override
    public String register(String username, String password, String email) {
        log.info("注册信息:{}-{}", username, email);

        // 1.检验用户或邮箱是否存在
        if (userMapper.existByUsernameOrEmail(username, email) != 0) {
            throw new UserException(ResultStatus.USER_OR_EMAIL_EXIT);
        }

        // 2.拷贝到User
        User user = new User();

        //  属性拷贝:用户名、邮箱
        user.setUsername(username);
        user.setEmail(email);

        // 密码加密处理
        user.setPassword(passwordEncoder.encode(password));

        // 设置账号状态: 1-正常, 0-禁用
        user.setStatus(StatusConstant.ENABLE);

        // 设置创建时间
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        // 3.添加到数据库
        userMapper.insert(user);

        return null;
    }

    @Override
    public Map<String, String> login(String username, String password) {

        // 1.委托AuthenticationManager authenticate进行用户认证
        UsernamePasswordAuthenticationToken authenticationUser =
                new UsernamePasswordAuthenticationToken(username, password);
        Authentication authentication = authenticationManager.authenticate(authenticationUser);

        // 2.获取用户ID,返回的是UserDetails对象
        SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
        String userId = securityUser.getUser().getId();

        // 3.将登录用户的信息存入Redis
        String key = AUTH_USER_KEY_PREFIX + userId;
        redisUtil.setObject(key, securityUser);

        // 4.生成uuid
        String jti = UUID.randomUUID().toString();

        // 5.生成Access Token 和 Refresh Token
        String accessToken = JwtUtil.generateToken(userId);
        String refreshToken = JwtUtil.generateRefreshToken(userId, jti);

        // 6.将Refresh Token信息存入Redis
        String refreshKey = REFRESH_TOKEN_KEY_PREFIX + jti;
        redisUtil.set(refreshKey, refreshToken, 604800000);

        log.info("用户登录:{}-{}", username, LocalDateTime.now());

        // 7.返回
        Map<String, String> tokens = new HashMap<>();
        tokens.put("accessToken", accessToken);
        tokens.put("refreshToken", refreshToken);

        return tokens;
    }

    @Override
    public String logout(String refreshToken) {

        // 1.从SecurityContextHolder中获取认证信息
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new UserException(ResultStatus.UNAUTHORIZED);
        }

        // 2.获取用户信息
        SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();

        // 3.删除Redis中用户缓存
        String key = AUTH_USER_KEY_PREFIX + securityUser.getUser().getId();
        redisUtil.del(key);
        log.info("退出登录: userId = {}, 删除用户信息", securityUser.getUser().getId());

        // 4. 验证refreshToken，获取Refresh Token中的信息: jti、userId
        Map<String, String> tokenInfo = JwtUtil.verifyRefreshToken(refreshToken);
        String refreshKey = REFRESH_TOKEN_KEY_PREFIX + tokenInfo.get("jti");
        redisUtil.del(refreshKey);
        log.info("退出登录: userId = {}, 删除Refresh Token缓存", securityUser.getUser().getId());

        SecurityContextHolder.clearContext();
        return "";
    }

    @Override
    public Map<String, String> refreshToken(String refreshToken) {

        // 1. 验证refreshToken，获取Refresh Token中的信息: jti、userId
        Map<String, String> tokenInfo = JwtUtil.verifyRefreshToken(refreshToken);

        // 2. 查询redis是否存在缓存
        String refreshKey = REFRESH_TOKEN_KEY_PREFIX + tokenInfo.get("jti");
        if(!redisUtil.hasKey(refreshKey)){
            throw new UserAuthenticationException(ResultStatus.UNAUTHORIZED);
        }

        // 5. 更新refreshToken, 生成新accessToken
        String newRefreshToken = JwtUtil.generateRefreshToken(tokenInfo.get("subject"),tokenInfo.get("jti"));
        String newAccessToken = JwtUtil.generateToken(tokenInfo.get("subject"));
        refreshKey = REFRESH_TOKEN_KEY_PREFIX + newRefreshToken;
        redisUtil.set(refreshKey, newAccessToken, 604800000);

        Map<String,String> tokens = new HashMap<>();
        tokens.put("newRefreshToken", newRefreshToken);
        tokens.put("newAccessToken", newAccessToken);

        return tokens;
    }
}
