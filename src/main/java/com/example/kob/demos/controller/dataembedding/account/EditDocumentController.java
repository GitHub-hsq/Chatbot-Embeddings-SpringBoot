package com.example.kob.demos.controller.dataembedding.account;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.example.kob.demos.mapper.laborembeddingsMapper;
import com.example.kob.demos.pojo.dto.editDocumentDTO;
import com.example.kob.demos.pojo.laborembeddings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class EditDocumentController {
    @Autowired
    private laborembeddingsMapper embeddingsMapper;

    @PostMapping("/api/EditDocuments")
    Map<String, String> editDocument(@RequestBody editDocumentDTO object) {
        Map<String, String> result = new HashMap<>();
        try{
            if(object.getOperation().equals("全员公开")) {
                embeddingsMapper.update(null, new UpdateWrapper<laborembeddings>()
                        .eq("id", object.getId())
                        .set("documentType", "全员公开"));
            } else if(object.getOperation().equals("管理层公开")) {
                embeddingsMapper.update(null, new UpdateWrapper<laborembeddings>()
                        .eq("id", object.getId())
                        .set("documentType", "管理层公开"));
            }
            result.put("status", "success");
            result.put("message", "操作成功");
            return result;
        } catch (Exception e) {
            result.put("status", "error");
            result.put("message", "操作失败");
            return result;
        }

    }
}
