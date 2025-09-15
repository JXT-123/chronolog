package com.jxt.chronolog.common.exception;


import com.jxt.chronolog.common.enums.ResultStatus;
import lombok.Getter;

@Getter
public class UserAuthenticationException extends RuntimeException {

    private final ResultStatus status;

    public UserAuthenticationException(ResultStatus status) {

        super(status.getMessage());
        this.status = status;
    }

}
