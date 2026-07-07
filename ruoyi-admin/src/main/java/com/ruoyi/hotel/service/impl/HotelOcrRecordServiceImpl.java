package com.ruoyi.hotel.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.hotel.mapper.HotelOcrRecordMapper;
import com.ruoyi.hotel.domain.HotelOcrRecord;
import com.ruoyi.hotel.service.IHotelOcrRecordService;

/**
 * 图片识别管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
@Service
public class HotelOcrRecordServiceImpl implements IHotelOcrRecordService 
{
    @Autowired
    private HotelOcrRecordMapper hotelOcrRecordMapper;

    /**
     * 查询图片识别管理
     * 
     * @param ocrId 图片识别管理主键
     * @return 图片识别管理
     */
    @Override
    public HotelOcrRecord selectHotelOcrRecordByOcrId(Long ocrId)
    {
        return hotelOcrRecordMapper.selectHotelOcrRecordByOcrId(ocrId);
    }

    /**
     * 查询图片识别管理列表
     * 
     * @param hotelOcrRecord 图片识别管理
     * @return 图片识别管理
     */
    @Override
    public List<HotelOcrRecord> selectHotelOcrRecordList(HotelOcrRecord hotelOcrRecord)
    {
        return hotelOcrRecordMapper.selectHotelOcrRecordList(hotelOcrRecord);
    }

    /**
     * 新增图片识别管理
     * 
     * @param hotelOcrRecord 图片识别管理
     * @return 结果
     */
    @Override
    public int insertHotelOcrRecord(HotelOcrRecord hotelOcrRecord)
    {
        hotelOcrRecord.setCreateTime(DateUtils.getNowDate());
        return hotelOcrRecordMapper.insertHotelOcrRecord(hotelOcrRecord);
    }

    /**
     * 修改图片识别管理
     * 
     * @param hotelOcrRecord 图片识别管理
     * @return 结果
     */
    @Override
    public int updateHotelOcrRecord(HotelOcrRecord hotelOcrRecord)
    {
        hotelOcrRecord.setUpdateTime(DateUtils.getNowDate());
        return hotelOcrRecordMapper.updateHotelOcrRecord(hotelOcrRecord);
    }

    /**
     * 批量删除图片识别管理
     * 
     * @param ocrIds 需要删除的图片识别管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelOcrRecordByOcrIds(Long[] ocrIds)
    {
        return hotelOcrRecordMapper.deleteHotelOcrRecordByOcrIds(ocrIds);
    }

    /**
     * 删除图片识别管理信息
     * 
     * @param ocrId 图片识别管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelOcrRecordByOcrId(Long ocrId)
    {
        return hotelOcrRecordMapper.deleteHotelOcrRecordByOcrId(ocrId);
    }
}
