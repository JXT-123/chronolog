package com.jxt.chronolog.domain.entity;


import lombok.Data;

import java.time.LocalDateTime;

/**
 * @description: 角色实体类
 * @author: JXT
 * @date: 2025-09-13 10:27
 * @version: 1.0
 */

@Data
public class Role {
    /**
     * 角色ID
     */
    private Integer id;

    /**
     * 角色名称
     */
    private String roleName;

    /**
     * 角色权限字符串（如：admin, user）
     */
    private String roleKey;

    /**
     * 角色描述
     */
    private String roleDesc;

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
}
