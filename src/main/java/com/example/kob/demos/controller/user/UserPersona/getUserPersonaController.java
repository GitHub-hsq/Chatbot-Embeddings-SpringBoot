package com.example.kob.demos.controller.user.UserPersona;

import com.example.kob.demos.mapper.UserRoleMapper;
import com.example.kob.demos.pojo.dto.roleManageDTO;
import com.example.kob.demos.service.user.UserPersona.getUserPersonaService;
import com.example.kob.demos.service.user.account.InfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class getUserPersonaController {
    @Autowired
    private getUserPersonaService service;
    @Autowired
    private InfoService infoService;
    @Autowired
    private UserRoleMapper userRoleMapper;


    @GetMapping("/api/getUserPersonaList")
    public List<roleManageDTO> getList() {
        Map<String, String> userInfo = infoService.getInfo();
        String userPersona = userRoleMapper.getUserPersona(Long.valueOf(userInfo.get("id")));

        if(userPersona.equals("管理员")) {
            return service.getOrdinaryList();
        } else if (userPersona.equals("超级管理员")) {
            return service.getList();
        } else {
            roleManageDTO object = new roleManageDTO(110120L,"警告，请立即停止违法行为！", "非法闯入者");
            List<roleManageDTO> result = new ArrayList<>();
            result.add(object);
            return result;
        }
    }
}
