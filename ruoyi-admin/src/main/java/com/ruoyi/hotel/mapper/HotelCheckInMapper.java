package com.ruoyi.hotel.mapper;

import java.util.List;
import com.ruoyi.hotel.domain.HotelCheckIn;

/**
 * 入住登记管理Mapper接口
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public interface HotelCheckInMapper 
{
    /**
     * 查询入住登记管理
     * 
     * @param id 入住登记管理主键
     * @return 入住登记管理
     */
    public HotelCheckIn selectHotelCheckInById(Long id);

    /**
     * 查询入住登记管理列表
     * 
     * @param hotelCheckIn 入住登记管理
     * @return 入住登记管理集合
     */
    public List<HotelCheckIn> selectHotelCheckInList(HotelCheckIn hotelCheckIn);

    /**
     * 新增入住登记管理
     * 
     * @param hotelCheckIn 入住登记管理
     * @return 结果
     */
    public int insertHotelCheckIn(HotelCheckIn hotelCheckIn);

    /**
     * 修改入住登记管理
     * 
     * @param hotelCheckIn 入住登记管理
     * @return 结果
     */
    public int updateHotelCheckIn(HotelCheckIn hotelCheckIn);

    /**
     * 删除入住登记管理
     * 
     * @param id 入住登记管理主键
     * @return 结果
     */
    public int deleteHotelCheckInById(Long id);

    /**
     * 批量删除入住登记管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHotelCheckInByIds(Long[] ids);
}
