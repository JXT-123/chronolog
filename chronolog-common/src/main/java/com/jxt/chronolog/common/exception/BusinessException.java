package com.jxt.chronolog.common.exception;


import com.jxt.chronolog.common.enums.ResultStatus;
import lombok.Getter;

/**
 * @description: 业务异常
 * @author: JXT
 * @date: 2025-09-11 17:14
 * @version: 1.0
 */

@Getter
public class BusinessException extends RuntimeException{

    private final ResultStatus code;

    public BusinessException(ResultStatus code,String message){
        super(message);
        this.code = code;
    }

    public BusinessException(ResultStatus resultStatus){
        super(resultStatus.getMessage());
        this.code = resultStatus;
    }
}
