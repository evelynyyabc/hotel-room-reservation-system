package com.ruoyi.common.utils;

import net.sourceforge.tess4j.Tesseract;
import java.io.File;

public class OcrUtil {

    public static String recognize(String imagePath) {
        try {
            System.setProperty("jna.library.path", "/opt/homebrew/lib");

            Tesseract tesseract = new Tesseract();

            // OCR语言包路径（Mac Homebrew）
            String tessdataPath = "/opt/homebrew/share/tessdata/";
            tesseract.setDatapath(tessdataPath);

            // 优先中文+英文；如果中文包未安装，先回退到英文，避免接口不可用。
            File chineseData = new File(tessdataPath + "chi_sim.traineddata");
            tesseract.setLanguage(chineseData.exists() ? "chi_sim+eng" : "eng");

            File file = new File(imagePath);

            return tesseract.doOCR(file);

        } catch (Exception e) {
            e.printStackTrace();
            return "OCR失败：" + e.getMessage();
        }
    }
}
