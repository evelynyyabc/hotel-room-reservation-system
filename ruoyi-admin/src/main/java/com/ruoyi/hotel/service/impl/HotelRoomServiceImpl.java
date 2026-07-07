package com.ruoyi.hotel.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.hotel.mapper.HotelRoomMapper;
import com.ruoyi.hotel.domain.HotelRoom;
import com.ruoyi.hotel.service.IHotelRoomService;

/**
 * 客房信息管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
@Service
public class HotelRoomServiceImpl implements IHotelRoomService 
{
    @Autowired
    private HotelRoomMapper hotelRoomMapper;

    /**
     * 查询客房信息管理
     * 
     * @param id 客房信息管理主键
     * @return 客房信息管理
     */
    @Override
    public HotelRoom selectHotelRoomById(Long id)
    {
        return hotelRoomMapper.selectHotelRoomById(id);
    }

    /**
     * 查询客房信息管理列表
     * 
     * @param hotelRoom 客房信息管理
     * @return 客房信息管理
     */
    @Override
    public List<HotelRoom> selectHotelRoomList(HotelRoom hotelRoom)
    {
        return hotelRoomMapper.selectHotelRoomList(hotelRoom);
    }

    /**
     * 新增客房信息管理
     * 
     * @param hotelRoom 客房信息管理
     * @return 结果
     */
    @Override
    public int insertHotelRoom(HotelRoom hotelRoom)
    {
        hotelRoom.setCreateTime(DateUtils.getNowDate());
        return hotelRoomMapper.insertHotelRoom(hotelRoom);
    }

    /**
     * 修改客房信息管理
     * 
     * @param hotelRoom 客房信息管理
     * @return 结果
     */
    @Override
    public int updateHotelRoom(HotelRoom hotelRoom)
    {
        hotelRoom.setUpdateTime(DateUtils.getNowDate());
        return hotelRoomMapper.updateHotelRoom(hotelRoom);
    }

    /**
     * 批量删除客房信息管理
     * 
     * @param ids 需要删除的客房信息管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelRoomByIds(Long[] ids)
    {
        return hotelRoomMapper.deleteHotelRoomByIds(ids);
    }

    /**
     * 删除客房信息管理信息
     * 
     * @param id 客房信息管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelRoomById(Long id)
    {
        return hotelRoomMapper.deleteHotelRoomById(id);
    }
}
