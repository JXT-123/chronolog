package com.jxt.chronolog.service.impl;


import com.jxt.chronolog.domain.entity.SecurityUser;
import com.jxt.chronolog.domain.entity.User;
import com.jxt.chronolog.domain.mapper.PermissionMapper;
import com.jxt.chronolog.domain.mapper.UserMapper;
import com.jxt.chronolog.service.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @description: UserDetailsService实现类
 * @author: JXT
 * @date: 2025-09-11 21:12
 * @version: 1.0
 */
@Slf4j
@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private PermissionMapper permissionMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userMapper.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在");
        }

        // 获取用户权限集合
        List<String> list = permissionMapper.selectPermsByUserId(user.getId());
        log.info("用户权限:{}",list);

        return new SecurityUser(user, list);

    }
}
