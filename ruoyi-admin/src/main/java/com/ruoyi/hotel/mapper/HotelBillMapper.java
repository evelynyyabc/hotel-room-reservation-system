package com.ruoyi.hotel.mapper;

import java.util.List;
import com.ruoyi.hotel.domain.HotelBill;

/**
 * 账单管理Mapper接口
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public interface HotelBillMapper 
{
    /**
     * 查询账单管理
     * 
     * @param id 账单管理主键
     * @return 账单管理
     */
    public HotelBill selectHotelBillById(Long id);

    /**
     * 查询账单管理列表
     * 
     * @param hotelBill 账单管理
     * @return 账单管理集合
     */
    public List<HotelBill> selectHotelBillList(HotelBill hotelBill);

    /**
     * 新增账单管理
     * 
     * @param hotelBill 账单管理
     * @return 结果
     */
    public int insertHotelBill(HotelBill hotelBill);

    /**
     * 修改账单管理
     * 
     * @param hotelBill 账单管理
     * @return 结果
     */
    public int updateHotelBill(HotelBill hotelBill);

    /**
     * 删除账单管理
     * 
     * @param id 账单管理主键
     * @return 结果
     */
    public int deleteHotelBillById(Long id);

    /**
     * 批量删除账单管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHotelBillByIds(Long[] ids);
}
