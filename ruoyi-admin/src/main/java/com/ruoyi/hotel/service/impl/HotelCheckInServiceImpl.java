package com.ruoyi.hotel.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.hotel.mapper.HotelCheckInMapper;
import com.ruoyi.hotel.domain.HotelCheckIn;
import com.ruoyi.hotel.service.IHotelCheckInService;

/**
 * 入住登记管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
@Service
public class HotelCheckInServiceImpl implements IHotelCheckInService 
{
    @Autowired
    private HotelCheckInMapper hotelCheckInMapper;

    /**
     * 查询入住登记管理
     * 
     * @param id 入住登记管理主键
     * @return 入住登记管理
     */
    @Override
    public HotelCheckIn selectHotelCheckInById(Long id)
    {
        return hotelCheckInMapper.selectHotelCheckInById(id);
    }

    /**
     * 查询入住登记管理列表
     * 
     * @param hotelCheckIn 入住登记管理
     * @return 入住登记管理
     */
    @Override
    public List<HotelCheckIn> selectHotelCheckInList(HotelCheckIn hotelCheckIn)
    {
        return hotelCheckInMapper.selectHotelCheckInList(hotelCheckIn);
    }

    /**
     * 新增入住登记管理
     * 
     * @param hotelCheckIn 入住登记管理
     * @return 结果
     */
    @Override
    public int insertHotelCheckIn(HotelCheckIn hotelCheckIn)
    {
        hotelCheckIn.setCreateTime(DateUtils.getNowDate());
        return hotelCheckInMapper.insertHotelCheckIn(hotelCheckIn);
    }

    /**
     * 修改入住登记管理
     * 
     * @param hotelCheckIn 入住登记管理
     * @return 结果
     */
    @Override
    public int updateHotelCheckIn(HotelCheckIn hotelCheckIn)
    {
        hotelCheckIn.setUpdateTime(DateUtils.getNowDate());
        return hotelCheckInMapper.updateHotelCheckIn(hotelCheckIn);
    }

    /**
     * 批量删除入住登记管理
     * 
     * @param ids 需要删除的入住登记管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelCheckInByIds(Long[] ids)
    {
        return hotelCheckInMapper.deleteHotelCheckInByIds(ids);
    }

    /**
     * 删除入住登记管理信息
     * 
     * @param id 入住登记管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelCheckInById(Long id)
    {
        return hotelCheckInMapper.deleteHotelCheckInById(id);
    }
}
