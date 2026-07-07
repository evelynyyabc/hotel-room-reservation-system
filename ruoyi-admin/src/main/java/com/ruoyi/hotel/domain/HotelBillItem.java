package com.ruoyi.hotel.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 账单明细管理对象 hotel_bill_item
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public class HotelBillItem extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 明细ID */
    private Long id;

    /** 账单ID */
    @Excel(name = "账单ID")
    private Long billId;

    /** 入住记录ID */
    @Excel(name = "入住记录ID")
    private Long checkInId;

    /** 费用类型(0房费 1迷你吧 2洗衣 3加床 4延迟退房 5其他) */
    @Excel(name = "费用类型(0房费 1迷你吧 2洗衣 3加床 4延迟退房 5其他)")
    private String itemType;

    /** 费用名称 */
    @Excel(name = "费用名称")
    private String itemName;

    /** 单价 */
    @Excel(name = "单价")
    private BigDecimal unitPrice;

    /** 数量 */
    @Excel(name = "数量")
    private Long quantity;

    /** 小计金额 */
    @Excel(name = "小计金额")
    private BigDecimal amount;

    /** 消费日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "消费日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date chargeDate;

    /** 明细描述 */
    @Excel(name = "明细描述")
    private String description;

    /** 删除标志 */
    private String delFlag;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setBillId(Long billId) 
    {
        this.billId = billId;
    }

    public Long getBillId() 
    {
        return billId;
    }

    public void setCheckInId(Long checkInId) 
    {
        this.checkInId = checkInId;
    }

    public Long getCheckInId() 
    {
        return checkInId;
    }

    public void setItemType(String itemType) 
    {
        this.itemType = itemType;
    }

    public String getItemType() 
    {
        return itemType;
    }

    public void setItemName(String itemName) 
    {
        this.itemName = itemName;
    }

    public String getItemName() 
    {
        return itemName;
    }

    public void setUnitPrice(BigDecimal unitPrice) 
    {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getUnitPrice() 
    {
        return unitPrice;
    }

    public void setQuantity(Long quantity) 
    {
        this.quantity = quantity;
    }

    public Long getQuantity() 
    {
        return quantity;
    }

    public void setAmount(BigDecimal amount) 
    {
        this.amount = amount;
    }

    public BigDecimal getAmount() 
    {
        return amount;
    }

    public void setChargeDate(Date chargeDate) 
    {
        this.chargeDate = chargeDate;
    }

    public Date getChargeDate() 
    {
        return chargeDate;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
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
            .append("billId", getBillId())
            .append("checkInId", getCheckInId())
            .append("itemType", getItemType())
            .append("itemName", getItemName())
            .append("unitPrice", getUnitPrice())
            .append("quantity", getQuantity())
            .append("amount", getAmount())
            .append("chargeDate", getChargeDate())
            .append("description", getDescription())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .toString();
    }
}
