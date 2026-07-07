package com.ruoyi.hotel.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 客房信息管理对象 hotel_room
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public class HotelRoom extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 房间ID */
    private Long id;

    /** 房间号 */
    @Excel(name = "房间号")
    private String roomNumber;

    /** 房型ID */
    @Excel(name = "房型ID")
    private Long roomTypeId;

    /** 楼层 */
    @Excel(name = "楼层")
    private Long floor;

    /** 房态(0空闲 1已预订 2入住 3清洁 4维修 5脏房) */
    @Excel(name = "房态(0空闲 1已预订 2入住 3清洁 4维修 5脏房)")
    private String roomStatus;

    /** 朝向 */
    @Excel(name = "朝向")
    private String orientation;

    /** 是否有窗(0无 1有) */
    @Excel(name = "是否有窗(0无 1有)")
    private String hasWindow;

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

    public void setRoomNumber(String roomNumber) 
    {
        this.roomNumber = roomNumber;
    }

    public String getRoomNumber() 
    {
        return roomNumber;
    }

    public void setRoomTypeId(Long roomTypeId) 
    {
        this.roomTypeId = roomTypeId;
    }

    public Long getRoomTypeId() 
    {
        return roomTypeId;
    }

    public void setFloor(Long floor) 
    {
        this.floor = floor;
    }

    public Long getFloor() 
    {
        return floor;
    }

    public void setRoomStatus(String roomStatus) 
    {
        this.roomStatus = roomStatus;
    }

    public String getRoomStatus() 
    {
        return roomStatus;
    }

    public void setOrientation(String orientation) 
    {
        this.orientation = orientation;
    }

    public String getOrientation() 
    {
        return orientation;
    }

    public void setHasWindow(String hasWindow) 
    {
        this.hasWindow = hasWindow;
    }

    public String getHasWindow() 
    {
        return hasWindow;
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
            .append("roomNumber", getRoomNumber())
            .append("roomTypeId", getRoomTypeId())
            .append("floor", getFloor())
            .append("roomStatus", getRoomStatus())
            .append("orientation", getOrientation())
            .append("hasWindow", getHasWindow())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .toString();
    }
}
