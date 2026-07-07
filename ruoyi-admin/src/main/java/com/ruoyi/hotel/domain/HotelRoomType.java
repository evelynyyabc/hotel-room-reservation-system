package com.ruoyi.hotel.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 客房类型管理对象 hotel_room_type
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public class HotelRoomType extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 房型ID */
    private Long id;

    /** 房型名称 */
    @Excel(name = "房型名称")
    private String typeName;

    /** 面积(㎡) */
    @Excel(name = "面积(㎡)")
    private BigDecimal area;

    /** 床型描述 */
    @Excel(name = "床型描述")
    private String bedType;

    /** 最大容纳人数 */
    @Excel(name = "最大容纳人数")
    private Long maxOccupancy;

    /** 基础价格(元/晚) */
    @Excel(name = "基础价格(元/晚)")
    private BigDecimal basePrice;

    /** 房型描述 */
    @Excel(name = "房型描述")
    private String description;

    /** 展示图片路径 */
    @Excel(name = "展示图片路径")
    private String imageUrl;

    /** 状态(0启用 1停用) */
    @Excel(name = "状态(0启用 1停用)")
    private String status;

    /** 删除标志(0正常 2删除) */
    private String delFlag;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setTypeName(String typeName) 
    {
        this.typeName = typeName;
    }

    public String getTypeName() 
    {
        return typeName;
    }

    public void setArea(BigDecimal area) 
    {
        this.area = area;
    }

    public BigDecimal getArea() 
    {
        return area;
    }

    public void setBedType(String bedType) 
    {
        this.bedType = bedType;
    }

    public String getBedType() 
    {
        return bedType;
    }

    public void setMaxOccupancy(Long maxOccupancy) 
    {
        this.maxOccupancy = maxOccupancy;
    }

    public Long getMaxOccupancy() 
    {
        return maxOccupancy;
    }

    public void setBasePrice(BigDecimal basePrice) 
    {
        this.basePrice = basePrice;
    }

    public BigDecimal getBasePrice() 
    {
        return basePrice;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setImageUrl(String imageUrl) 
    {
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() 
    {
        return imageUrl;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("typeName", getTypeName())
            .append("area", getArea())
            .append("bedType", getBedType())
            .append("maxOccupancy", getMaxOccupancy())
            .append("basePrice", getBasePrice())
            .append("description", getDescription())
            .append("imageUrl", getImageUrl())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .toString();
    }
}
