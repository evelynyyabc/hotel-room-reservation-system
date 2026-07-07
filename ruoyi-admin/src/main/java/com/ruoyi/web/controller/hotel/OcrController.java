package com.ruoyi.web.controller.hotel;

import com.ruoyi.common.utils.OcrUtil;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.UUID;

@RestController
@RequestMapping("/hotel/ocr")
public class OcrController {

    @PostMapping("/recognize")
    public AjaxResult recognize(@RequestParam("file") MultipartFile file) {

        try {
            // 1. 生成临时文件路径
            String path = System.getProperty("java.io.tmpdir")
                    + UUID.randomUUID() + ".png";

            File tempFile = new File(path);
            file.transferTo(tempFile);

            // 2. OCR识别
            String result = OcrUtil.recognize(tempFile.getAbsolutePath());

            // 3. 返回结果
            return AjaxResult.success(result);

        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error("OCR识别失败：" + e.getMessage());
        }
    }
}