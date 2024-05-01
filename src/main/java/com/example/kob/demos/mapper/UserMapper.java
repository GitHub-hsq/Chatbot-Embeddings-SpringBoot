package com.example.kob.demos.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.kob.demos.pojo.User;
import org.apache.ibatis.annotations.Select;

public interface UserMapper extends BaseMapper<User> {
    @Select("SELECT * FROM user WHERE username = #{username}")
    User getUser(String username);// 获取身份
}
