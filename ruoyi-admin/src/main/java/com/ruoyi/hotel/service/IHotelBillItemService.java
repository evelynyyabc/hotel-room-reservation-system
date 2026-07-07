package com.ruoyi.hotel.service;

import java.util.List;
import com.ruoyi.hotel.domain.HotelBillItem;

/**
 * 账单明细管理Service接口
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public interface IHotelBillItemService 
{
    /**
     * 查询账单明细管理
     * 
     * @param id 账单明细管理主键
     * @return 账单明细管理
     */
    public HotelBillItem selectHotelBillItemById(Long id);

    /**
     * 查询账单明细管理列表
     * 
     * @param hotelBillItem 账单明细管理
     * @return 账单明细管理集合
     */
    public List<HotelBillItem> selectHotelBillItemList(HotelBillItem hotelBillItem);

    /**
     * 新增账单明细管理
     * 
     * @param hotelBillItem 账单明细管理
     * @return 结果
     */
    public int insertHotelBillItem(HotelBillItem hotelBillItem);

    /**
     * 修改账单明细管理
     * 
     * @param hotelBillItem 账单明细管理
     * @return 结果
     */
    public int updateHotelBillItem(HotelBillItem hotelBillItem);

    /**
     * 批量删除账单明细管理
     * 
     * @param ids 需要删除的账单明细管理主键集合
     * @return 结果
     */
    public int deleteHotelBillItemByIds(Long[] ids);

    /**
     * 删除账单明细管理信息
     * 
     * @param id 账单明细管理主键
     * @return 结果
     */
    public int deleteHotelBillItemById(Long id);
}
