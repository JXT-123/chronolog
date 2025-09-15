package com.jxt.chronolog.domain.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jxt.chronolog.domain.entity.Article;

import java.util.List;

/**
 * @description: 文章Mapper
 * @author: JXT
 * @date: 2025-09-15 11:23
 * @version: 1.0
 */

public interface ArticleMapper extends BaseMapper<Article> {

    List<Article> selectAll();

    void createArticle(Article article);

}
