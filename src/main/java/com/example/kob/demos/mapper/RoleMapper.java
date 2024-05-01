package com.example.kob.demos.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.kob.demos.pojo.role;
import org.apache.ibatis.annotations.Select;


public interface RoleMapper extends BaseMapper<role> {
    @Select("SELECT id,persona FROM role WHERE persona = #{persona}")
    role getPersona(String persona);// 获取身份
}
