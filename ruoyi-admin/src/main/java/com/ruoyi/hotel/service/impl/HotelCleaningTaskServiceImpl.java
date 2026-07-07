package com.ruoyi.hotel.service.impl;

import java.util.List;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.hotel.domain.HotelCleaningTask;
import com.ruoyi.hotel.domain.HotelRoom;
import com.ruoyi.hotel.mapper.HotelCleaningTaskMapper;
import com.ruoyi.hotel.mapper.HotelRoomMapper;
import com.ruoyi.hotel.service.IHotelCleaningTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HotelCleaningTaskServiceImpl implements IHotelCleaningTaskService
{
    @Autowired
    private HotelCleaningTaskMapper hotelCleaningTaskMapper;

    @Autowired
    private HotelRoomMapper hotelRoomMapper;

    @Override
    public HotelCleaningTask selectHotelCleaningTaskById(Long id)
    {
        return hotelCleaningTaskMapper.selectHotelCleaningTaskById(id);
    }

    @Override
    public List<HotelCleaningTask> selectHotelCleaningTaskList(HotelCleaningTask hotelCleaningTask)
    {
        return hotelCleaningTaskMapper.selectHotelCleaningTaskList(hotelCleaningTask);
    }

    @Override
    public int insertHotelCleaningTask(HotelCleaningTask hotelCleaningTask)
    {
        hotelCleaningTask.setCreateTime(DateUtils.getNowDate());
        if (hotelCleaningTask.getTaskStatus() == null || hotelCleaningTask.getTaskStatus().isEmpty())
        {
            hotelCleaningTask.setTaskStatus("0");
        }
        if (hotelCleaningTask.getSource() == null || hotelCleaningTask.getSource().isEmpty())
        {
            hotelCleaningTask.setSource("manual");
        }
        if (hotelCleaningTask.getDelFlag() == null || hotelCleaningTask.getDelFlag().isEmpty())
        {
            hotelCleaningTask.setDelFlag("0");
        }
        return hotelCleaningTaskMapper.insertHotelCleaningTask(hotelCleaningTask);
    }

    @Override
    public int updateHotelCleaningTask(HotelCleaningTask hotelCleaningTask)
    {
        hotelCleaningTask.setUpdateTime(DateUtils.getNowDate());
        return hotelCleaningTaskMapper.updateHotelCleaningTask(hotelCleaningTask);
    }

    @Override
    public int deleteHotelCleaningTaskByIds(Long[] ids)
    {
        return hotelCleaningTaskMapper.deleteHotelCleaningTaskByIds(ids);
    }

    @Override
    public int deleteHotelCleaningTaskById(Long id)
    {
        return hotelCleaningTaskMapper.deleteHotelCleaningTaskById(id);
    }

    @Override
    public int startCleaning(Long id)
    {
        HotelCleaningTask task = requireTask(id);
        task.setTaskStatus("1");
        task.setStartTime(DateUtils.getNowDate());
        task.setUpdateTime(DateUtils.getNowDate());
        return hotelCleaningTaskMapper.updateHotelCleaningTask(task);
    }

    @Override
    public int completeCleaning(Long id)
    {
        HotelCleaningTask task = requireTask(id);
        task.setTaskStatus("2");
        task.setCompleteTime(DateUtils.getNowDate());
        task.setUpdateTime(DateUtils.getNowDate());
        return hotelCleaningTaskMapper.updateHotelCleaningTask(task);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int approveCleaning(Long id)
    {
        HotelCleaningTask task = requireTask(id);
        task.setTaskStatus("3");
        task.setCheckResult("0");
        task.setCheckTime(DateUtils.getNowDate());
        task.setUpdateTime(DateUtils.getNowDate());

        HotelRoom room = hotelRoomMapper.selectHotelRoomById(task.getRoomId());
        if (room != null)
        {
            room.setRoomStatus("0");
            room.setUpdateTime(DateUtils.getNowDate());
            hotelRoomMapper.updateHotelRoom(room);
        }
        return hotelCleaningTaskMapper.updateHotelCleaningTask(task);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int rejectCleaning(Long id, String rejectReason)
    {
        HotelCleaningTask task = requireTask(id);
        task.setTaskStatus("4");
        task.setCheckResult("1");
        task.setRejectReason(rejectReason);
        task.setCheckTime(DateUtils.getNowDate());
        task.setUpdateTime(DateUtils.getNowDate());

        HotelRoom room = hotelRoomMapper.selectHotelRoomById(task.getRoomId());
        if (room != null)
        {
            room.setRoomStatus("5");
            room.setUpdateTime(DateUtils.getNowDate());
            hotelRoomMapper.updateHotelRoom(room);
        }
        return hotelCleaningTaskMapper.updateHotelCleaningTask(task);
    }

    private HotelCleaningTask requireTask(Long id)
    {
        HotelCleaningTask task = hotelCleaningTaskMapper.selectHotelCleaningTaskById(id);
        if (task == null)
        {
            throw new RuntimeException("清洁任务不存在");
        }
        return task;
    }
}
