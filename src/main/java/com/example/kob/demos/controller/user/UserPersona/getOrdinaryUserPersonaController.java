package com.example.kob.demos.controller.user.UserPersona;

import com.example.kob.demos.pojo.dto.roleManageDTO;
import com.example.kob.demos.service.user.UserPersona.getUserPersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class getOrdinaryUserPersonaController {
    @Autowired
    private getUserPersonaService service;
    @GetMapping("/api/getOrdinaryUserPersonaList")
    public List<roleManageDTO> getList() {
        return service.getOrdinaryList();
    }
}
