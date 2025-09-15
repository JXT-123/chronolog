package com.jxt.chronolog.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @description: 文章实体类
 * @author: JXT
 * @date: 2025-09-15 09:29
 * @version: 1.0
 */

@Data
@TableName("article")
public class Article {

    @TableId(type = IdType.AUTO)
    private String id;
    private String title;
    private String content;
    private String coverImage;
    private Integer status;
    private Boolean isTop;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String categoryId;
    private String userId;

}
