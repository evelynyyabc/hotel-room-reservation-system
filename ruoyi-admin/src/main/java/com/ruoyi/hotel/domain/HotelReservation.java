package com.ruoyi.hotel.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 客房预订管理对象 hotel_reservation
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public class HotelReservation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 预订ID */
    private Long id;

    /** 预订编号 */
    @Excel(name = "预订编号")
    private String reservationCode;

    /** 客户ID */
    @Excel(name = "客户ID")
    private Long customerId;

    /** 房型ID */
    @Excel(name = "房型ID")
    private Long roomTypeId;

    /** 房间ID(可为空) */
    @Excel(name = "房间ID(可为空)")
    private Long roomId;

    /** 预计入住日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "预计入住日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date checkInDate;

    /** 预计退房日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "预计退房日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date checkOutDate;

    /** 入住天数 */
    @Excel(name = "入住天数")
    private Long nights;

    /** 预估总房费 */
    @Excel(name = "预估总房费")
    private BigDecimal estimatedPrice;

    /** 预订状态(0待确认 1已确认 2已转入住 3已取消 4NoShow) */
    @Excel(name = "预订状态(0待确认 1已确认 2已转入住 3已取消 4NoShow)")
    private String status;

    /** 取消原因 */
    @Excel(name = "取消原因")
    private String cancelReason;

    /** 预订来源 */
    @Excel(name = "预订来源")
    private String source;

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

    public void setReservationCode(String reservationCode) 
    {
        this.reservationCode = reservationCode;
    }

    public String getReservationCode() 
    {
        return reservationCode;
    }

    public void setCustomerId(Long customerId) 
    {
        this.customerId = customerId;
    }

    public Long getCustomerId() 
    {
        return customerId;
    }

    public void setRoomTypeId(Long roomTypeId) 
    {
        this.roomTypeId = roomTypeId;
    }

    public Long getRoomTypeId() 
    {
        return roomTypeId;
    }

    public void setRoomId(Long roomId) 
    {
        this.roomId = roomId;
    }

    public Long getRoomId() 
    {
        return roomId;
    }

    public void setCheckInDate(Date checkInDate) 
    {
        this.checkInDate = checkInDate;
    }

    public Date getCheckInDate() 
    {
        return checkInDate;
    }

    public void setCheckOutDate(Date checkOutDate) 
    {
        this.checkOutDate = checkOutDate;
    }

    public Date getCheckOutDate() 
    {
        return checkOutDate;
    }

    public void setNights(Long nights) 
    {
        this.nights = nights;
    }

    public Long getNights() 
    {
        return nights;
    }

    public void setEstimatedPrice(BigDecimal estimatedPrice) 
    {
        this.estimatedPrice = estimatedPrice;
    }

    public BigDecimal getEstimatedPrice() 
    {
        return estimatedPrice;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setCancelReason(String cancelReason) 
    {
        this.cancelReason = cancelReason;
    }

    public String getCancelReason() 
    {
        return cancelReason;
    }

    public void setSource(String source) 
    {
        this.source = source;
    }

    public String getSource() 
    {
        return source;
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
            .append("reservationCode", getReservationCode())
            .append("customerId", getCustomerId())
            .append("roomTypeId", getRoomTypeId())
            .append("roomId", getRoomId())
            .append("checkInDate", getCheckInDate())
            .append("checkOutDate", getCheckOutDate())
            .append("nights", getNights())
            .append("estimatedPrice", getEstimatedPrice())
            .append("status", getStatus())
            .append("cancelReason", getCancelReason())
            .append("source", getSource())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .toString();
    }
}
