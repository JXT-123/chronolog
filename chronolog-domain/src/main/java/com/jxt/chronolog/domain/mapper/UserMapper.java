package com.jxt.chronolog.domain.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jxt.chronolog.domain.entity.User;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * @description: User的Mapper接口
 * @author: JXT
 * @date: 2025-09-11 13:46
 * @version: 1.0
 */

public interface UserMapper extends BaseMapper<User> {

    @Select("SELECT * FROM user WHERE username = #{name}")
    User selectByName(String name);

    @Select("SELECT COUNT(*) FROM user WHERE username = #{username} OR email = #{email}")
    int existByUsernameOrEmail(@Param("username") String username, @Param("email") String email);

    @Select("SELECT * FROM user WHERE username = #{username}")
    User findByUsername(String username);
}
