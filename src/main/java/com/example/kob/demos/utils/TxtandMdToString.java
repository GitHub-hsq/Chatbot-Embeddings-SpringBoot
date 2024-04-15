package com.example.kob.demos.utils;

import java.nio.file.Files;
import java.nio.file.Paths;
public class TxtandMdToString {
    public static String convertTxtFileToString(String filePath) {
        try {
            // 读取文件到String
            byte[] encoded = Files.readAllBytes(Paths.get(filePath));
            return new String(encoded);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {
        // 假设有一个文件路径
        String filePath = "src/main/java/com/example/kob/demos/uploadFiles/b727ce5c-207a-419e-ac96-5631706f0972.md";
        String fileContent = convertTxtFileToString(filePath);
        System.out.println("转化后的内容是：" + fileContent);
    }
}
