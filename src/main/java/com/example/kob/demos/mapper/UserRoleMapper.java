package com.example.kob.demos.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.kob.demos.pojo.dto.deleteDocumentsDTO;
import com.example.kob.demos.pojo.dto.roleManageDTO;
import com.example.kob.demos.pojo.userrole;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface UserRoleMapper extends BaseMapper<userrole> {
//    @Select("SELECT userid,username,persona FROM user JOIN userrole ON user.id = userrole.userid JOIN role ON userrole.roleid = role.id")
//    List<roleManageDTO> getUserPersonaList();// 获取用户身份列表
    @Select("SELECT userid, username, persona " +
            "FROM user " +
            "JOIN userrole ON user.id = userrole.userid " +
            "JOIN role ON userrole.roleid = role.id " +
            "ORDER BY " +
            "CASE persona " +
            "    WHEN '超级管理员' THEN 1 " +
            "    WHEN '管理员' THEN 2 " +
            "    WHEN '普通用户' THEN 3 " +
            "    ELSE 4 " +
            "END")
    List<roleManageDTO> getUserPersonaList();


    @Select("SELECT userid,username,persona FROM user JOIN userrole ON user.id = userrole.userid JOIN role ON userrole.roleid = role.id WHERE role.persona = '普通用户'")
    List<roleManageDTO> getOrdinaryUserPersonaList();// 获取普通用户身份列表

    @Delete("DELETE FROM userrole WHERE userid = #{userid}")
    int deleteUser(Long userid);

    @Select("SELECT persona FROM user JOIN userrole ON user.id = userrole.userid JOIN role ON userrole.roleid = role.id WHERE userid = #{userid}")
    String getUserPersona(Long userid);
}
