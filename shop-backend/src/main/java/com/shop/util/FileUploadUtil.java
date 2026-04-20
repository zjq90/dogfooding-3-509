package com.shop.util;

import cn.hutool.core.util.IdUtil;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

public class FileUploadUtil {

    public static String uploadFile(MultipartFile file, String uploadPath) {
        if (file == null || file.isEmpty()) {
            return null;
        }
        
        File dir = new File(uploadPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        String originalFilename = file.getOriginalFilename();
        String extension = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }
        
        String newFileName = IdUtil.simpleUUID() + extension;
        
        try {
            file.transferTo(new File(uploadPath, newFileName));
            return newFileName;
        } catch (IOException e) {
            throw new RuntimeException("文件上传失败", e);
        }
    }

    public static void deleteFile(String uploadPath, String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            return;
        }
        File file = new File(uploadPath, fileName);
        if (file.exists()) {
            file.delete();
        }
    }
}
