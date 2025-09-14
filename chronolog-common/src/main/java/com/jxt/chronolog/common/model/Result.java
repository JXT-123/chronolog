package com.jxt.chronolog.common.model;


import com.jxt.chronolog.common.enums.ResultStatus;

import lombok.Data;

import java.io.Serializable;

/**
 * @description: 统一响应结果
 * @author: JXT
 * @date: 2025-09-11 17:21
 * @version: 1.0
 */

@Data
public class Result<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer code;
    private String message;
    private T data;

    // 成功响应
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(ResultStatus.SUCCESS.getCode());
        result.setMessage(ResultStatus.SUCCESS.getMessage());
        result.setData(data);
        return result;
    }

    // 失败响应
    public static <T> Result<T> error(ResultStatus status) {
        Result<T> result = new Result<>();
        result.setCode(status.getCode());
        result.setMessage(status.getMessage());
        return result;
    }


    public static <T> Result<T> error(ResultStatus code, String message) {
        Result<T> result = new Result<>();
        result.setCode(code.getCode());
        result.setMessage(message);
        return result;
    }

    public static <T> Result<T> error(ResultStatus code, String message, T data) {
        Result<T> result = new Result<>();
        result.setCode(code.getCode());
        result.setMessage(message);
        result.setData(data);
        return result;
    }


}
