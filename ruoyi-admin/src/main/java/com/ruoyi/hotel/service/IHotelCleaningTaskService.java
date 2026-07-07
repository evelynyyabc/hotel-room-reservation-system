package com.ruoyi.hotel.service;

import java.util.List;

import com.ruoyi.hotel.domain.HotelCleaningTask;

public interface IHotelCleaningTaskService
{
    public HotelCleaningTask selectHotelCleaningTaskById(Long id);

    public List<HotelCleaningTask> selectHotelCleaningTaskList(HotelCleaningTask hotelCleaningTask);

    public int insertHotelCleaningTask(HotelCleaningTask hotelCleaningTask);

    public int updateHotelCleaningTask(HotelCleaningTask hotelCleaningTask);

    public int deleteHotelCleaningTaskByIds(Long[] ids);

    public int deleteHotelCleaningTaskById(Long id);

    public int startCleaning(Long id);

    public int completeCleaning(Long id);

    public int approveCleaning(Long id);

    public int rejectCleaning(Long id, String rejectReason);
}
