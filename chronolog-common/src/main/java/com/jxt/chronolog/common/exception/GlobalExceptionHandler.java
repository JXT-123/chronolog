package com.jxt.chronolog.common.exception;


import com.jxt.chronolog.common.enums.ResultStatus;
import com.jxt.chronolog.common.model.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.*;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.HashMap;
import java.util.Map;

/**
 * @description: 全局异常处理
 * @author: JXT
 * @date: 2025-09-11 17:18
 * @version: 1.0
 */

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理业务异常
     */
    @ExceptionHandler(BusinessException.class)
    public Result<?> handleBusinessException(BusinessException e) {
        log.error("业务异常: [{}]-{}",e.getCode().getCode(),e.getMessage());
        return Result.error(e.getCode());
    }

    /**
     * 用户异常处理
     * @param e
     * @return
     */
    @ExceptionHandler(UserException.class)
    public Result<?> handleUserRegisterException(UserException e) {
        log.error("注册异常: [{}]-{}",e.getStatus(),e.getStatus().getMessage());
        return Result.error(e.getStatus());
    }

    @ExceptionHandler(UserAuthenticationException.class)
    public Result<?> handleUserAuthenticationException(UserAuthenticationException e) {
        log.info("Token刷新错误: Refresh Token-{}",e.getStatus().getMessage());
        return Result.error(e.getStatus());
    }


    /**
     * 认证异常处理
     * @param e 异常
     * @return
     */
    @ExceptionHandler({
            AccessDeniedException.class,
            AuthenticationException.class,
            InsufficientAuthenticationException.class,
            UsernameNotFoundException.class
    })
    public Result<?> handleAuthException(Exception e) {

        log.error("认证异常: [{}]-{}",e.getClass(),e.getMessage());

        Class<?> exceptionName = e.getClass();
        Map<Class<?>,ResultStatus> exceptionMap = Map.of(
                AccessDeniedException.class,ResultStatus.FORBIDDEN,
                BadCredentialsException.class,ResultStatus.INVALID_CREDENTIALS,
                UsernameNotFoundException.class,ResultStatus.USER_NOT_FOUND,
                DisabledException.class,ResultStatus.USER_DISABLED,
                LockedException.class,ResultStatus.USER_LOCKED,
                AccountExpiredException.class,ResultStatus.CREDENTIALS_EXPIRED,
                CredentialsExpiredException.class,ResultStatus.CREDENTIALS_EXPIRED,
                InsufficientAuthenticationException.class,ResultStatus.UNAUTHORIZED,
                AuthorizationDeniedException.class,ResultStatus.FORBIDDEN
        );

        if(exceptionMap.containsKey(exceptionName)){
            return Result.error(exceptionMap.get(exceptionName));
        }
        return Result.error(ResultStatus.SYSTEM_ERROR);
    }


    /**
     * 请求方式错误异常
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public Result<?> handleException(HttpRequestMethodNotSupportedException e) {
        log.error("请求方式异常: {}", e.getMessage(), e);
        return Result.error(ResultStatus.BAD_REQUEST);
    }


    /**
     * 处理所有未捕获异常
     */
    @ExceptionHandler(Exception.class)
    public Result<?> handleAllExceptions(Exception e) {
        log.error("未捕获异常: {}", e.getMessage(), e);
        return Result.error(ResultStatus.SYSTEM_ERROR, "系统繁忙，请稍后再试");
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public Result<?> handleNotFound(NoHandlerFoundException e) {
        log.warn("资源未找到: {} {}", e.getHttpMethod(), e.getRequestURL());
        return Result.error(ResultStatus.NOT_FOUND, "接口或资源不存在");
    }


}
