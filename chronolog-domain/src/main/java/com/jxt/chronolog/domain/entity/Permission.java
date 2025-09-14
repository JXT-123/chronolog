package com.jxt.chronolog.domain.entity;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @description: 权限实体类
 * @author: JXT
 * @date: 2025-09-13 10:28
 * @version: 1.0
 */

@Data
public class Permission {
    /**
     * 权限ID
     */
    private Integer id;

    /**
     * 父权限ID（0为顶级权限）
     */
    private Integer parentId;

    /**
     * 权限名称
     */
    private String permissionName;

    /**
     * 权限标识（如：user:add, system:user:list）
     */
    private String permissionKey;

    /**
     * 权限类型(1:目录, 2:菜单, 3:按钮/接口)
     */
    private Integer permissionType;

    /**
     * 路由地址/访问路径
     */
    private String path;

    /**
     * 前端组件路径
     */
    private String component;

    /**
     * 菜单图标
     */
    private String icon;

    /**
     * 显示排序
     */
    private Integer sort;

    /**
     * 状态(1:正常, 0:禁用)
     */
    private Integer status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 子权限列表（非数据库字段，用于树形结构）
     */
    private List<Permission> children;
}