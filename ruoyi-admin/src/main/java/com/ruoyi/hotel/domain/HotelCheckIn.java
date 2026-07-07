package com.ruoyi.hotel.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 入住登记管理对象 hotel_check_in
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public class HotelCheckIn extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 入住ID */
    private Long id;

    /** 入住编号 */
    @Excel(name = "入住编号")
    private String checkInCode;

    /** 预订ID(散客为空) */
    @Excel(name = "预订ID(散客为空)")
    private Long reservationId;

    /** 客户ID */
    @Excel(name = "客户ID")
    private Long customerId;

    /** 房间ID */
    @Excel(name = "房间ID")
    private Long roomId;

    /** 房型ID */
    @Excel(name = "房型ID")
    private Long roomTypeId;

    /** 实际入住日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "实际入住日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date checkInDate;

    /** 预计退房日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "预计退房日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date expectedCheckOutDate;

    /** 实际退房日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "实际退房日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date actualCheckOutDate;

    /** 入住天数 */
    @Excel(name = "入住天数")
    private Long nights;

    /** 入住时房费单价快照 */
    @Excel(name = "入住时房费单价快照")
    private BigDecimal pricePerNight;

    /** 押金金额 */
    @Excel(name = "押金金额")
    private BigDecimal depositAmount;

    /** 房费总额 */
    @Excel(name = "房费总额")
    private BigDecimal totalRoomCharge;

    /** 附加消费总额 */
    @Excel(name = "附加消费总额")
    private BigDecimal totalExtraCharge;

    /** 账单总金额 */
    @Excel(name = "账单总金额")
    private BigDecimal totalAmount;

    /** 已退还押金 */
    @Excel(name = "已退还押金")
    private BigDecimal depositReturned;

    /** 是否有换房(0否 1是) */
    @Excel(name = "是否有换房(0否 1是)")
    private String hasRoomChange;

    /** 换房前原房间ID */
    @Excel(name = "换房前原房间ID")
    private Long originalRoomId;

    /** 入住状态(0入住中 1已退房 2提前退房) */
    @Excel(name = "入住状态(0入住中 1已退房 2提前退房)")
    private String status;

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

    public void setCheckInCode(String checkInCode) 
    {
        this.checkInCode = checkInCode;
    }

    public String getCheckInCode() 
    {
        return checkInCode;
    }

    public void setReservationId(Long reservationId) 
    {
        this.reservationId = reservationId;
    }

    public Long getReservationId() 
    {
        return reservationId;
    }

    public void setCustomerId(Long customerId) 
    {
        this.customerId = customerId;
    }

    public Long getCustomerId() 
    {
        return customerId;
    }

    public void setRoomId(Long roomId) 
    {
        this.roomId = roomId;
    }

    public Long getRoomId() 
    {
        return roomId;
    }

    public void setRoomTypeId(Long roomTypeId) 
    {
        this.roomTypeId = roomTypeId;
    }

    public Long getRoomTypeId() 
    {
        return roomTypeId;
    }

    public void setCheckInDate(Date checkInDate) 
    {
        this.checkInDate = checkInDate;
    }

    public Date getCheckInDate() 
    {
        return checkInDate;
    }

    public void setExpectedCheckOutDate(Date expectedCheckOutDate) 
    {
        this.expectedCheckOutDate = expectedCheckOutDate;
    }

    public Date getExpectedCheckOutDate() 
    {
        return expectedCheckOutDate;
    }

    public void setActualCheckOutDate(Date actualCheckOutDate) 
    {
        this.actualCheckOutDate = actualCheckOutDate;
    }

    public Date getActualCheckOutDate() 
    {
        return actualCheckOutDate;
    }

    public void setNights(Long nights) 
    {
        this.nights = nights;
    }

    public Long getNights() 
    {
        return nights;
    }

    public void setPricePerNight(BigDecimal pricePerNight) 
    {
        this.pricePerNight = pricePerNight;
    }

    public BigDecimal getPricePerNight() 
    {
        return pricePerNight;
    }

    public void setDepositAmount(BigDecimal depositAmount) 
    {
        this.depositAmount = depositAmount;
    }

    public BigDecimal getDepositAmount() 
    {
        return depositAmount;
    }

    public void setTotalRoomCharge(BigDecimal totalRoomCharge) 
    {
        this.totalRoomCharge = totalRoomCharge;
    }

    public BigDecimal getTotalRoomCharge() 
    {
        return totalRoomCharge;
    }

    public void setTotalExtraCharge(BigDecimal totalExtraCharge) 
    {
        this.totalExtraCharge = totalExtraCharge;
    }

    public BigDecimal getTotalExtraCharge() 
    {
        return totalExtraCharge;
    }

    public void setTotalAmount(BigDecimal totalAmount) 
    {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() 
    {
        return totalAmount;
    }

    public void setDepositReturned(BigDecimal depositReturned) 
    {
        this.depositReturned = depositReturned;
    }

    public BigDecimal getDepositReturned() 
    {
        return depositReturned;
    }

    public void setHasRoomChange(String hasRoomChange) 
    {
        this.hasRoomChange = hasRoomChange;
    }

    public String getHasRoomChange() 
    {
        return hasRoomChange;
    }

    public void setOriginalRoomId(Long originalRoomId) 
    {
        this.originalRoomId = originalRoomId;
    }

    public Long getOriginalRoomId() 
    {
        return originalRoomId;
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
            .append("checkInCode", getCheckInCode())
            .append("reservationId", getReservationId())
            .append("customerId", getCustomerId())
            .append("roomId", getRoomId())
            .append("roomTypeId", getRoomTypeId())
            .append("checkInDate", getCheckInDate())
            .append("expectedCheckOutDate", getExpectedCheckOutDate())
            .append("actualCheckOutDate", getActualCheckOutDate())
            .append("nights", getNights())
            .append("pricePerNight", getPricePerNight())
            .append("depositAmount", getDepositAmount())
            .append("totalRoomCharge", getTotalRoomCharge())
            .append("totalExtraCharge", getTotalExtraCharge())
            .append("totalAmount", getTotalAmount())
            .append("depositReturned", getDepositReturned())
            .append("hasRoomChange", getHasRoomChange())
            .append("originalRoomId", getOriginalRoomId())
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
