package com.jxt.chronolog.web.controller;


import com.jxt.chronolog.common.model.Result;
import com.jxt.chronolog.domain.entity.Article;
import com.jxt.chronolog.service.service.ArticleService;
import com.jxt.chronolog.web.dto.ArticleCreateRequestDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @description: 文章控制器
 * @author: JXT
 * @date: 2025-09-15 11:28
 * @version: 1.0
 */
@Slf4j
@RestController
@RequestMapping("article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @GetMapping("/all")
    @PreAuthorize("hasAuthority('system:article:all')")
    public Result<List> selectAll() {
        return Result.success(articleService.selectAll());
    }

    @PostMapping("/create")
    public Result<String> create(@RequestBody ArticleCreateRequestDTO articleCreateRequestDTO) {

        log.info("文章创建请求：{}",articleCreateRequestDTO.getTitle());

        return Result.success(articleService.create(
                articleCreateRequestDTO.getTitle(),
                articleCreateRequestDTO.getContent(),
                articleCreateRequestDTO.getStatus(),
                articleCreateRequestDTO.getCategoryId(),
                articleCreateRequestDTO.getTagIds()
        ));

    }

}
