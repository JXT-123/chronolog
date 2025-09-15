package com.jxt.chronolog.web.dto;


import lombok.Data;

import java.util.List;

/**
 * @description: 文章创建请求DTO
 * @author: JXT
 * @date: 2025-09-15 14:30
 * @version: 1.0
 */
@Data
public class ArticleCreateRequestDTO {

    // 标题
    private String title;

    // 文章内容
    private String content;

    // 状态：1-草稿 2-发布 3-私密
    private Integer status;

    // 分类ID
    private String categoryId;

    // 标签ID列表
    private List<Long> tagIds;

}
