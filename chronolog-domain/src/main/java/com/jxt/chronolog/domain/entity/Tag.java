package com.jxt.chronolog.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @description: 文章标签实体类
 * @author: JXT
 * @date: 2025-09-15 11:20
 * @version: 1.0
 */
@Data
@TableName("tag")
public class Tag {

    @TableId(type = IdType.AUTO)
    private String id;
    private String name;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
