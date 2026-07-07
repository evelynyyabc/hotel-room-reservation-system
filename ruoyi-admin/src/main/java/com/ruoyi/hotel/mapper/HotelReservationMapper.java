package com.ruoyi.hotel.mapper;

import java.util.List;
import com.ruoyi.hotel.domain.HotelReservation;

/**
 * 客房预订管理Mapper接口
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public interface HotelReservationMapper 
{
    /**
     * 查询客房预订管理
     * 
     * @param id 客房预订管理主键
     * @return 客房预订管理
     */
    public HotelReservation selectHotelReservationById(Long id);

    /**
     * 查询客房预订管理列表
     * 
     * @param hotelReservation 客房预订管理
     * @return 客房预订管理集合
     */
    public List<HotelReservation> selectHotelReservationList(HotelReservation hotelReservation);

    /**
     * 新增客房预订管理
     * 
     * @param hotelReservation 客房预订管理
     * @return 结果
     */
    public int insertHotelReservation(HotelReservation hotelReservation);

    /**
     * 修改客房预订管理
     * 
     * @param hotelReservation 客房预订管理
     * @return 结果
     */
    public int updateHotelReservation(HotelReservation hotelReservation);

    /**
     * 删除客房预订管理
     * 
     * @param id 客房预订管理主键
     * @return 结果
     */
    public int deleteHotelReservationById(Long id);

    /**
     * 批量删除客房预订管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHotelReservationByIds(Long[] ids);
}
