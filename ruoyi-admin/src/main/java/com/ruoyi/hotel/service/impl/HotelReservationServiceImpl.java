package com.ruoyi.hotel.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import com.ruoyi.hotel.mapper.HotelReservationMapper;
import com.ruoyi.hotel.domain.HotelReservation;
import com.ruoyi.hotel.service.IHotelReservationService;

/**
 * 客房预订管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
@Service
public class HotelReservationServiceImpl implements IHotelReservationService 
{
    @Autowired
    private HotelReservationMapper hotelReservationMapper;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * 查询客房预订管理
     * 
     * @param id 客房预订管理主键
     * @return 客房预订管理
     */
    @Override
    public HotelReservation selectHotelReservationById(Long id)
    {
        return hotelReservationMapper.selectHotelReservationById(id);
    }

    /**
     * 查询客房预订管理列表
     * 
     * @param hotelReservation 客房预订管理
     * @return 客房预订管理
     */
    @Override
    public List<HotelReservation> selectHotelReservationList(HotelReservation hotelReservation)
    {
        return hotelReservationMapper.selectHotelReservationList(hotelReservation);
    }

    /**
     * 新增客房预订管理
     * 
     * @param hotelReservation 客房预订管理
     * @return 结果
     */
    @Override
    public int insertHotelReservation(HotelReservation hotelReservation)
    {
        if (countReservationConflict(hotelReservation) > 0)
        {
            throw new RuntimeException("该房间在所选日期内已有预订，请更换房间或调整日期");
        }
        hotelReservation.setCreateTime(DateUtils.getNowDate());
        if (hotelReservation.getStatus() == null || hotelReservation.getStatus().isEmpty())
        {
            hotelReservation.setStatus("1");
        }
        if (hotelReservation.getDelFlag() == null || hotelReservation.getDelFlag().isEmpty())
        {
            hotelReservation.setDelFlag("0");
        }
        return hotelReservationMapper.insertHotelReservation(hotelReservation);
    }

    @Override
    public int countReservationConflict(HotelReservation hotelReservation)
    {
        if (hotelReservation == null || hotelReservation.getRoomId() == null
                || hotelReservation.getCheckInDate() == null || hotelReservation.getCheckOutDate() == null)
        {
            return 0;
        }
        Long id = hotelReservation.getId() == null ? -1L : hotelReservation.getId();
        Integer count = jdbcTemplate.queryForObject(
                "select count(*) from hotel_reservation "
                        + "where del_flag = '0' and status in ('0','1') "
                        + "and room_id = ? and id <> ? "
                        + "and check_in_date < ? and check_out_date > ?",
                Integer.class,
                hotelReservation.getRoomId(), id, hotelReservation.getCheckOutDate(), hotelReservation.getCheckInDate());
        return count == null ? 0 : count;
    }

    /**
     * 修改客房预订管理
     * 
     * @param hotelReservation 客房预订管理
     * @return 结果
     */
    @Override
    public int updateHotelReservation(HotelReservation hotelReservation)
    {
        if (countReservationConflict(hotelReservation) > 0)
        {
            throw new RuntimeException("该房间在所选日期内已有预订，请更换房间或调整日期");
        }
        hotelReservation.setUpdateTime(DateUtils.getNowDate());
        return hotelReservationMapper.updateHotelReservation(hotelReservation);
    }

    /**
     * 批量删除客房预订管理
     * 
     * @param ids 需要删除的客房预订管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelReservationByIds(Long[] ids)
    {
        return hotelReservationMapper.deleteHotelReservationByIds(ids);
    }

    /**
     * 删除客房预订管理信息
     * 
     * @param id 客房预订管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelReservationById(Long id)
    {
        return hotelReservationMapper.deleteHotelReservationById(id);
    }
}
