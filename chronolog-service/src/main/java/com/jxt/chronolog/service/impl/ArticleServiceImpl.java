package com.jxt.chronolog.service.impl;


import com.jxt.chronolog.domain.entity.Article;
import com.jxt.chronolog.domain.entity.SecurityUser;
import com.jxt.chronolog.domain.mapper.ArticleMapper;
import com.jxt.chronolog.service.service.ArticleService;
import jakarta.servlet.Servlet;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @description: 文章服务实现类
 * @author: JXT
 * @date: 2025-09-15 11:27
 * @version: 1.0
 */

@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleMapper articleMapper;
    @Autowired
    private Servlet servlet;

    @Override
    public List<Article> selectAll() {

        return articleMapper.selectAll();
    }

    @Override
    public String create(String title, String content, Integer status, String categoryId, List<Long> tagIds) {

        // 1. 获取用户id
        SecurityUser securityUser =  (SecurityUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        // 2. 封装文章数据
        Article article = new Article();
        article.setTitle(title);
        article.setContent(content);
        article.setCoverImage(null);
        article.setStatus(status);
        article.setIsTop(false);
        article.setCategoryId(categoryId);
        article.setUserId(securityUser.getUser().getId());

        // 3. 插入文章数据，MyBatis-Plus自动填充ID字段
        articleMapper.insert(article);

        // 4. 检查标签是否都存在，不存在创建

        // 5. 通过文章ID插入文章_标签关联表






        return "";
    }
}
