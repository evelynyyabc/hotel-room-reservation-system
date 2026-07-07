package com.ruoyi.hotel.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.hotel.mapper.HotelRoomTypeMapper;
import com.ruoyi.hotel.domain.HotelRoomType;
import com.ruoyi.hotel.service.IHotelRoomTypeService;

/**
 * 客房类型管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
@Service
public class HotelRoomTypeServiceImpl implements IHotelRoomTypeService 
{
    @Autowired
    private HotelRoomTypeMapper hotelRoomTypeMapper;

    /**
     * 查询客房类型管理
     * 
     * @param id 客房类型管理主键
     * @return 客房类型管理
     */
    @Override
    public HotelRoomType selectHotelRoomTypeById(Long id)
    {
        return hotelRoomTypeMapper.selectHotelRoomTypeById(id);
    }

    /**
     * 查询客房类型管理列表
     * 
     * @param hotelRoomType 客房类型管理
     * @return 客房类型管理
     */
    @Override
    public List<HotelRoomType> selectHotelRoomTypeList(HotelRoomType hotelRoomType)
    {
        return hotelRoomTypeMapper.selectHotelRoomTypeList(hotelRoomType);
    }

    /**
     * 新增客房类型管理
     * 
     * @param hotelRoomType 客房类型管理
     * @return 结果
     */
    @Override
    public int insertHotelRoomType(HotelRoomType hotelRoomType)
    {
        hotelRoomType.setCreateTime(DateUtils.getNowDate());
        return hotelRoomTypeMapper.insertHotelRoomType(hotelRoomType);
    }

    /**
     * 修改客房类型管理
     * 
     * @param hotelRoomType 客房类型管理
     * @return 结果
     */
    @Override
    public int updateHotelRoomType(HotelRoomType hotelRoomType)
    {
        hotelRoomType.setUpdateTime(DateUtils.getNowDate());
        return hotelRoomTypeMapper.updateHotelRoomType(hotelRoomType);
    }

    /**
     * 批量删除客房类型管理
     * 
     * @param ids 需要删除的客房类型管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelRoomTypeByIds(Long[] ids)
    {
        return hotelRoomTypeMapper.deleteHotelRoomTypeByIds(ids);
    }

    /**
     * 删除客房类型管理信息
     * 
     * @param id 客房类型管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelRoomTypeById(Long id)
    {
        return hotelRoomTypeMapper.deleteHotelRoomTypeById(id);
    }
}
