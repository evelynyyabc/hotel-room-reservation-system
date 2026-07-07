package com.ruoyi.hotel.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 账单管理对象 hotel_bill
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public class HotelBill extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 账单ID */
    private Long id;

    /** 账单编号 */
    @Excel(name = "账单编号")
    private String billCode;

    /** 入住记录ID */
    @Excel(name = "入住记录ID")
    private Long checkInId;

    /** 客户ID */
    @Excel(name = "客户ID")
    private Long customerId;

    /** 房间ID */
    @Excel(name = "房间ID")
    private Long roomId;

    /** 账单日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "账单日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date billDate;

    /** 房费小计 */
    @Excel(name = "房费小计")
    private BigDecimal roomCharge;

    /** 附加消费小计 */
    @Excel(name = "附加消费小计")
    private BigDecimal extraCharge;

    /** 账单总金额 */
    @Excel(name = "账单总金额")
    private BigDecimal totalAmount;

    /** 已收押金 */
    @Excel(name = "已收押金")
    private BigDecimal depositPaid;

    /** 已退押金 */
    @Excel(name = "已退押金")
    private BigDecimal depositReturned;

    /** 实际应付金额 */
    @Excel(name = "实际应付金额")
    private BigDecimal actualPayment;

    /** 支付方式 */
    @Excel(name = "支付方式")
    private String paymentMethod;

    /** 发票状态(0未开 1已开) */
    @Excel(name = "发票状态(0未开 1已开)")
    private String invoiceStatus;

    /** 发票抬头 */
    @Excel(name = "发票抬头")
    private String invoiceTitle;

    /** 发票类型 */
    @Excel(name = "发票类型")
    private String invoiceType;

    /** 账单状态(0未结算 1已结算) */
    @Excel(name = "账单状态(0未结算 1已结算)")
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

    public void setBillCode(String billCode) 
    {
        this.billCode = billCode;
    }

    public String getBillCode() 
    {
        return billCode;
    }

    public void setCheckInId(Long checkInId) 
    {
        this.checkInId = checkInId;
    }

    public Long getCheckInId() 
    {
        return checkInId;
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

    public void setBillDate(Date billDate) 
    {
        this.billDate = billDate;
    }

    public Date getBillDate() 
    {
        return billDate;
    }

    public void setRoomCharge(BigDecimal roomCharge) 
    {
        this.roomCharge = roomCharge;
    }

    public BigDecimal getRoomCharge() 
    {
        return roomCharge;
    }

    public void setExtraCharge(BigDecimal extraCharge) 
    {
        this.extraCharge = extraCharge;
    }

    public BigDecimal getExtraCharge() 
    {
        return extraCharge;
    }

    public void setTotalAmount(BigDecimal totalAmount) 
    {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() 
    {
        return totalAmount;
    }

    public void setDepositPaid(BigDecimal depositPaid) 
    {
        this.depositPaid = depositPaid;
    }

    public BigDecimal getDepositPaid() 
    {
        return depositPaid;
    }

    public void setDepositReturned(BigDecimal depositReturned) 
    {
        this.depositReturned = depositReturned;
    }

    public BigDecimal getDepositReturned() 
    {
        return depositReturned;
    }

    public void setActualPayment(BigDecimal actualPayment) 
    {
        this.actualPayment = actualPayment;
    }

    public BigDecimal getActualPayment() 
    {
        return actualPayment;
    }

    public void setPaymentMethod(String paymentMethod) 
    {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentMethod() 
    {
        return paymentMethod;
    }

    public void setInvoiceStatus(String invoiceStatus) 
    {
        this.invoiceStatus = invoiceStatus;
    }

    public String getInvoiceStatus() 
    {
        return invoiceStatus;
    }

    public void setInvoiceTitle(String invoiceTitle) 
    {
        this.invoiceTitle = invoiceTitle;
    }

    public String getInvoiceTitle() 
    {
        return invoiceTitle;
    }

    public void setInvoiceType(String invoiceType) 
    {
        this.invoiceType = invoiceType;
    }

    public String getInvoiceType() 
    {
        return invoiceType;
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
            .append("billCode", getBillCode())
            .append("checkInId", getCheckInId())
            .append("customerId", getCustomerId())
            .append("roomId", getRoomId())
            .append("billDate", getBillDate())
            .append("roomCharge", getRoomCharge())
            .append("extraCharge", getExtraCharge())
            .append("totalAmount", getTotalAmount())
            .append("depositPaid", getDepositPaid())
            .append("depositReturned", getDepositReturned())
            .append("actualPayment", getActualPayment())
            .append("paymentMethod", getPaymentMethod())
            .append("invoiceStatus", getInvoiceStatus())
            .append("invoiceTitle", getInvoiceTitle())
            .append("invoiceType", getInvoiceType())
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
