package com.example.kob.demos.service.impl.user.UserPersona;

import com.example.kob.demos.mapper.UserRoleMapper;
import com.example.kob.demos.pojo.dto.roleManageDTO;
import com.example.kob.demos.service.user.UserPersona.getUserPersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class getUserPersonaServiceImpl implements getUserPersonaService {
    @Autowired
    private UserRoleMapper userRoleMapper;
    @Override
    public List<roleManageDTO> getList() {
        return userRoleMapper.getUserPersonaList();
    }

    @Override
    public List<roleManageDTO> getOrdinaryList() {
        return userRoleMapper.getOrdinaryUserPersonaList();
    }
}
