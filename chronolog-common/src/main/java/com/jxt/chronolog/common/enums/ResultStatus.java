package com.jxt.chronolog.common.enums;


import lombok.Getter;

/**
 * @description: 响应状态码枚举
 * @author: JXT
 * @date: 2025-09-11 17:15
 * @version: 1.0
 */

@Getter
public enum ResultStatus {

    // 通用响应码
    SUCCESS(200,"成功"),

    BAD_REQUEST(400, "错误的请求"),
    UNAUTHORIZED(401, "未授权"),
    FORBIDDEN(403, "权限不足"),
    NOT_FOUND(404, "资源未找到"),
    METHOD_NOT_ALLOWED(405, "方法不允许"),
    SYSTEM_ERROR(500, "系统错误"),

    // 认证相关
    INVALID_CREDENTIALS(40101, "用户名或密码错误"),
    USER_NOT_FOUND(40102, "用户不存在"),
    USER_DISABLED(40103, "用户已被禁用"),
    USER_LOCKED(40104, "用户已被锁定"),
    ACCOUNT_EXPIRED(40105, "账户已过期"),
    CREDENTIALS_EXPIRED(40106, "凭证已过期"),
    TOKEN_INVALID(40107, "无效的令牌"),
    TOKEN_EXPIRED(40108, "令牌已过期"),

    // 注册相关
    USER_OR_EMAIL_EXIT(40110,"用户或邮箱已注册");

    private final Integer code;
    private final String message;

    ResultStatus(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}