package com.jxt.chronolog.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @description: 文章分类实体类
 * @author: JXT
 * @date: 2025-09-15 11:19
 * @version: 1.0
 */
@Data
@TableName("category")
public class Category {

    @TableId(type = IdType.AUTO)
    private String id;
    private String name;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
