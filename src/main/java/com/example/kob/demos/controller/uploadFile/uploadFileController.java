package com.example.kob.demos.controller.uploadFile;

import com.example.kob.demos.pojo.dto.uploadFileTypeDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;


import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
public class uploadFileController {

    SimpleDateFormat sdf = new SimpleDateFormat("/yyyy/MM/dd/");

    @PostMapping("/api/uploadfile")
    public Map<String, String> getToken(HttpServletRequest request) {
        Map<String, String> result = new HashMap<>();
        try {
            Part filePart = request.getPart("file"); // 获取上传的文件
            String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString(); // MSIE fix.

            // 检查文件扩展名是否符合枚举定义的类型
            String fileExtension = fileName.substring(fileName.lastIndexOf(".") + 1);
            boolean isAllowedFileType = false;

            for (uploadFileTypeDTO fileType : uploadFileTypeDTO.values()) {
                if (fileType.name().equalsIgnoreCase(fileExtension)) {
                    isAllowedFileType = true;
                    break;
                }
            }

            if (!isAllowedFileType) {
                result.put("status", "error");
                result.put("message", "文件类型不对");
                return result;
            }
            String format = sdf.format(new Date());
            // 保存文件的文件夹
           // String realPath = request.getServletContext().getRealPath("/") + format;
            String realPath = "src/main/java/com/example/kob/demos/uploadFiles";

            File folder = new File(realPath);
            if (!folder.exists()) {
                folder.mkdirs();
            }
            // 考虑到文件可能会重名
            String newName = UUID.randomUUID() + "." + fileExtension;
            // 保存文件
            filePart.write(new File(folder, newName).getAbsolutePath());
            result.put("status", "success");
            result.put("url", new File(folder, newName).getAbsolutePath());
        } catch (IOException | ServletException e) {
            result.put("status", "error");
            result.put("message", e.getMessage());
            return result;
        }
        return result;
    }
}
