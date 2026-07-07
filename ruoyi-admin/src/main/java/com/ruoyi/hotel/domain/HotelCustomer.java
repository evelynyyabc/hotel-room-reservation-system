package com.ruoyi.hotel.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 客户信息管理对象 hotel_customer
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public class HotelCustomer extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 客户ID */
    private Long id;

    /** 客户姓名 */
    @Excel(name = "客户姓名")
    private String name;

    /** 身份证号(AES加密存储) */
    @Excel(name = "身份证号(AES加密存储)")
    private String idCardEncrypted;

    /** 手机号 */
    @Excel(name = "手机号")
    private String phone;

    /** 性别(0男 1女 2未知) */
    @Excel(name = "性别(0男 1女 2未知)")
    private String gender;

    /** 邮箱 */
    @Excel(name = "邮箱")
    private String email;

    /** 黑名单(0正常 1黑名单) */
    @Excel(name = "黑名单(0正常 1黑名单)")
    private String isBlacklist;

    /** 黑名单原因 */
    @Excel(name = "黑名单原因")
    private String blacklistReason;

    /** 累计入住次数 */
    @Excel(name = "累计入住次数")
    private Long totalStays;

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

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setIdCardEncrypted(String idCardEncrypted) 
    {
        this.idCardEncrypted = idCardEncrypted;
    }

    public String getIdCardEncrypted() 
    {
        return idCardEncrypted;
    }

    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }

    public void setGender(String gender) 
    {
        this.gender = gender;
    }

    public String getGender() 
    {
        return gender;
    }

    public void setEmail(String email) 
    {
        this.email = email;
    }

    public String getEmail() 
    {
        return email;
    }

    public void setIsBlacklist(String isBlacklist) 
    {
        this.isBlacklist = isBlacklist;
    }

    public String getIsBlacklist() 
    {
        return isBlacklist;
    }

    public void setBlacklistReason(String blacklistReason) 
    {
        this.blacklistReason = blacklistReason;
    }

    public String getBlacklistReason() 
    {
        return blacklistReason;
    }

    public void setTotalStays(Long totalStays) 
    {
        this.totalStays = totalStays;
    }

    public Long getTotalStays() 
    {
        return totalStays;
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
            .append("name", getName())
            .append("idCardEncrypted", getIdCardEncrypted())
            .append("phone", getPhone())
            .append("gender", getGender())
            .append("email", getEmail())
            .append("isBlacklist", getIsBlacklist())
            .append("blacklistReason", getBlacklistReason())
            .append("totalStays", getTotalStays())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .toString();
    }
}
