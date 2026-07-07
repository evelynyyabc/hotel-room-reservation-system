package com.ruoyi.hotel.mapper;

import java.util.List;
import com.ruoyi.hotel.domain.HotelOcrRecord;

/**
 * 图片识别管理Mapper接口
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public interface HotelOcrRecordMapper 
{
    /**
     * 查询图片识别管理
     * 
     * @param ocrId 图片识别管理主键
     * @return 图片识别管理
     */
    public HotelOcrRecord selectHotelOcrRecordByOcrId(Long ocrId);

    /**
     * 查询图片识别管理列表
     * 
     * @param hotelOcrRecord 图片识别管理
     * @return 图片识别管理集合
     */
    public List<HotelOcrRecord> selectHotelOcrRecordList(HotelOcrRecord hotelOcrRecord);

    /**
     * 新增图片识别管理
     * 
     * @param hotelOcrRecord 图片识别管理
     * @return 结果
     */
    public int insertHotelOcrRecord(HotelOcrRecord hotelOcrRecord);

    /**
     * 修改图片识别管理
     * 
     * @param hotelOcrRecord 图片识别管理
     * @return 结果
     */
    public int updateHotelOcrRecord(HotelOcrRecord hotelOcrRecord);

    /**
     * 删除图片识别管理
     * 
     * @param ocrId 图片识别管理主键
     * @return 结果
     */
    public int deleteHotelOcrRecordByOcrId(Long ocrId);

    /**
     * 批量删除图片识别管理
     * 
     * @param ocrIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHotelOcrRecordByOcrIds(Long[] ocrIds);
}
