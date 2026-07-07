package com.ruoyi.hotel.service;

import java.util.List;
import com.ruoyi.hotel.domain.HotelRoom;

/**
 * 客房信息管理Service接口
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public interface IHotelRoomService 
{
    /**
     * 查询客房信息管理
     * 
     * @param id 客房信息管理主键
     * @return 客房信息管理
     */
    public HotelRoom selectHotelRoomById(Long id);

    /**
     * 查询客房信息管理列表
     * 
     * @param hotelRoom 客房信息管理
     * @return 客房信息管理集合
     */
    public List<HotelRoom> selectHotelRoomList(HotelRoom hotelRoom);

    /**
     * 新增客房信息管理
     * 
     * @param hotelRoom 客房信息管理
     * @return 结果
     */
    public int insertHotelRoom(HotelRoom hotelRoom);

    /**
     * 修改客房信息管理
     * 
     * @param hotelRoom 客房信息管理
     * @return 结果
     */
    public int updateHotelRoom(HotelRoom hotelRoom);

    /**
     * 批量删除客房信息管理
     * 
     * @param ids 需要删除的客房信息管理主键集合
     * @return 结果
     */
    public int deleteHotelRoomByIds(Long[] ids);

    /**
     * 删除客房信息管理信息
     * 
     * @param id 客房信息管理主键
     * @return 结果
     */
    public int deleteHotelRoomById(Long id);
}
