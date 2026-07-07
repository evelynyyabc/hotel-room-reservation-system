package com.ruoyi.hotel.service;

import java.util.List;
import com.ruoyi.hotel.domain.HotelReservation;

/**
 * 客房预订管理Service接口
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public interface IHotelReservationService 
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
     * 检查预订日期是否与已有预订冲突
     *
     * @param hotelReservation 客房预订管理
     * @return 冲突数量
     */
    public int countReservationConflict(HotelReservation hotelReservation);

    /**
     * 修改客房预订管理
     * 
     * @param hotelReservation 客房预订管理
     * @return 结果
     */
    public int updateHotelReservation(HotelReservation hotelReservation);

    /**
     * 批量删除客房预订管理
     * 
     * @param ids 需要删除的客房预订管理主键集合
     * @return 结果
     */
    public int deleteHotelReservationByIds(Long[] ids);

    /**
     * 删除客房预订管理信息
     * 
     * @param id 客房预订管理主键
     * @return 结果
     */
    public int deleteHotelReservationById(Long id);
}
