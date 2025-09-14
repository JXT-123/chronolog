package com.jxt.chronolog.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @description: 用户实体类
 * @author: JXT
 * @date: 2025-09-11 13:40
 * @version: 1.0
 */

@Data
@TableName("user")
public class User {

    @TableId(type = IdType.AUTO)
    private String id;
    private String username;
    private String email;
    private String password;
    private Integer status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
