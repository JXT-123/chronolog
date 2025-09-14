package com.jxt.chronolog.domain.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jxt.chronolog.domain.entity.Permission;

import java.util.List;

/**
 * @description: 权限表Mapper
 * @author: JXT
 * @date: 2025-09-13 10:32
 * @version: 1.0
 */

public interface PermissionMapper extends BaseMapper<Permission> {

    List<String> selectPermsByUserId(String name);

}
