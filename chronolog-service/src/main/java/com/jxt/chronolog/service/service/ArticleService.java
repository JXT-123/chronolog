package com.jxt.chronolog.service.service;


import com.jxt.chronolog.domain.entity.Article;

import java.util.List;

/**
 * @description: 文章服务接口
 * @author: JXT
 * @date: 2025-09-15 07:47
 * @version: 1.0
 */

public interface ArticleService {

    List<Article> selectAll();

    String create(String title, String content, Integer status, String categoryId, List<Long> tagIds);

}
