package com.ruoyi.hotel.mapper;

import java.util.List;

import com.ruoyi.hotel.domain.HotelCleaningTask;

public interface HotelCleaningTaskMapper
{
    public HotelCleaningTask selectHotelCleaningTaskById(Long id);

    public List<HotelCleaningTask> selectHotelCleaningTaskList(HotelCleaningTask hotelCleaningTask);

    public int insertHotelCleaningTask(HotelCleaningTask hotelCleaningTask);

    public int updateHotelCleaningTask(HotelCleaningTask hotelCleaningTask);

    public int deleteHotelCleaningTaskById(Long id);

    public int deleteHotelCleaningTaskByIds(Long[] ids);
}
