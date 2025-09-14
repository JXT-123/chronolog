package com.jxt.chronolog.web.filter;


import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.exceptions.SignatureVerificationException;
import com.auth0.jwt.exceptions.TokenExpiredException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jxt.chronolog.common.enums.ResultStatus;
import com.jxt.chronolog.common.model.Result;
import com.jxt.chronolog.common.utils.JwtUtil;
import com.jxt.chronolog.common.utils.RedisUtil;
import com.jxt.chronolog.domain.entity.SecurityUser;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static com.jxt.chronolog.common.constant.PrefixConstant.AUTH_USER_KEY_PREFIX;

/**
 * @description: JWT 认证过滤器
 * @author: JXT
 * @date: 2025-09-12 12:49
 * @version: 1.0
 */

@Slf4j
@Component
public class JwtAuthenticationTokenFilter extends OncePerRequestFilter {

    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private ObjectMapper objectMapper;


    private static final List<String> EXCLUDED_PATHS = Collections.singletonList("/auth/");

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        // 过滤放行请求
        boolean isExcludedPath = EXCLUDED_PATHS.stream()
                .anyMatch(s -> request.getRequestURI().startsWith(s));

        if (isExcludedPath) {
            filterChain.doFilter(request, response);
            return;
        }

        // 1.获取请求头中的token
        String authorizationHeader = request.getHeader("Authorization");
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            log.info("认证异常:{}", ResultStatus.BAD_REQUEST.getMessage());
            sendExceptionResponse(response, ResultStatus.BAD_REQUEST);
            return;
        }
        String token = authorizationHeader.substring(7);

        try {
            // 2.解析用户ID
            String userId = JwtUtil.verifyToken(token);

            // 3.从Redis中查询用户信息,查询到即已登录
            String key = AUTH_USER_KEY_PREFIX + userId;
            SecurityUser securityUser = redisUtil.getObject(key, SecurityUser.class);
            if (securityUser == null) {
                log.info("认证异常:{}", ResultStatus.UNAUTHORIZED.getMessage());
                sendExceptionResponse(response, ResultStatus.UNAUTHORIZED);
                return;
            }

            // 4.存入SecurityContextHolder
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(securityUser, null, securityUser.getAuthorities());

            SecurityContextHolder.getContext().setAuthentication(authenticationToken);

            // 5.放行
            filterChain.doFilter(request, response);
        } catch (TokenExpiredException e) {
            log.info("认证异常:{}", ResultStatus.TOKEN_EXPIRED.getMessage());
            sendExceptionResponse(response, ResultStatus.TOKEN_EXPIRED);
        } catch (IllegalArgumentException | SignatureVerificationException | JWTDecodeException e) {
            log.info("认证异常:{}", ResultStatus.TOKEN_INVALID.getMessage());
            sendExceptionResponse(response, ResultStatus.TOKEN_INVALID);
        }

    }

    private void sendExceptionResponse(HttpServletResponse response, ResultStatus status) throws IOException {

        response.setStatus(ResultStatus.SUCCESS.getCode());
        response.setContentType("application/json;charset=UTF-8");

        Result<String> result = Result.error(status);

        String json = objectMapper.writeValueAsString(result);
        response.getWriter().write(json);
        response.getWriter().flush();

    }
}
