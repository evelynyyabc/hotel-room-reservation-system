package com.ruoyi.hotel.mapper;

import java.util.List;
import com.ruoyi.hotel.domain.HotelRoomType;

/**
 * 客房类型管理Mapper接口
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public interface HotelRoomTypeMapper 
{
    /**
     * 查询客房类型管理
     * 
     * @param id 客房类型管理主键
     * @return 客房类型管理
     */
    public HotelRoomType selectHotelRoomTypeById(Long id);

    /**
     * 查询客房类型管理列表
     * 
     * @param hotelRoomType 客房类型管理
     * @return 客房类型管理集合
     */
    public List<HotelRoomType> selectHotelRoomTypeList(HotelRoomType hotelRoomType);

    /**
     * 新增客房类型管理
     * 
     * @param hotelRoomType 客房类型管理
     * @return 结果
     */
    public int insertHotelRoomType(HotelRoomType hotelRoomType);

    /**
     * 修改客房类型管理
     * 
     * @param hotelRoomType 客房类型管理
     * @return 结果
     */
    public int updateHotelRoomType(HotelRoomType hotelRoomType);

    /**
     * 删除客房类型管理
     * 
     * @param id 客房类型管理主键
     * @return 结果
     */
    public int deleteHotelRoomTypeById(Long id);

    /**
     * 批量删除客房类型管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHotelRoomTypeByIds(Long[] ids);
}
