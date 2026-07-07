package com.ruoyi.hotel.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 图片识别管理对象 hotel_ocr_record
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public class HotelOcrRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 识别记录ID */
    @Excel(name = "识别记录ID")
    private Long ocrId;

    /** 图片名称 */
    @Excel(name = "图片名称")
    private String imageName;

    /** 图片路径 */
    @Excel(name = "图片路径")
    private String imagePath;

    /** 图片类型 */
    @Excel(name = "图片类型")
    private String imageType;

    /** 识别结果 */
    @Excel(name = "识别结果")
    private String ocrResult;

    /** 识别状态：0待识别 1已识别 2识别失败 */
    @Excel(name = "识别状态：0待识别 1已识别 2识别失败")
    private String ocrStatus;

    /** 识别时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "识别时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date recognizeTime;

    /** 错误信息 */
    private String errorMessage;

    public void setOcrId(Long ocrId) 
    {
        this.ocrId = ocrId;
    }

    public Long getOcrId() 
    {
        return ocrId;
    }

    public void setImageName(String imageName) 
    {
        this.imageName = imageName;
    }

    public String getImageName() 
    {
        return imageName;
    }

    public void setImagePath(String imagePath) 
    {
        this.imagePath = imagePath;
    }

    public String getImagePath() 
    {
        return imagePath;
    }

    public void setImageType(String imageType) 
    {
        this.imageType = imageType;
    }

    public String getImageType() 
    {
        return imageType;
    }

    public void setOcrResult(String ocrResult) 
    {
        this.ocrResult = ocrResult;
    }

    public String getOcrResult() 
    {
        return ocrResult;
    }

    public void setOcrStatus(String ocrStatus) 
    {
        this.ocrStatus = ocrStatus;
    }

    public String getOcrStatus() 
    {
        return ocrStatus;
    }

    public void setRecognizeTime(Date recognizeTime) 
    {
        this.recognizeTime = recognizeTime;
    }

    public Date getRecognizeTime() 
    {
        return recognizeTime;
    }

    public void setErrorMessage(String errorMessage) 
    {
        this.errorMessage = errorMessage;
    }

    public String getErrorMessage() 
    {
        return errorMessage;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ocrId", getOcrId())
            .append("imageName", getImageName())
            .append("imagePath", getImagePath())
            .append("imageType", getImageType())
            .append("ocrResult", getOcrResult())
            .append("ocrStatus", getOcrStatus())
            .append("recognizeTime", getRecognizeTime())
            .append("errorMessage", getErrorMessage())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
