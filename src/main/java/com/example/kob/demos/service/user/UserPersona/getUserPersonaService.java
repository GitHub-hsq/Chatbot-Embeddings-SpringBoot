package com.example.kob.demos.service.user.UserPersona;

import com.example.kob.demos.pojo.dto.roleManageDTO;

import java.util.List;

public interface getUserPersonaService {
    List<roleManageDTO> getList();
    List<roleManageDTO> getOrdinaryList();
}
