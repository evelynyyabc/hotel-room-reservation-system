package com.ruoyi.hotel.service.impl;

import java.util.List;
import java.math.BigDecimal;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.hotel.mapper.HotelBillItemMapper;
import com.ruoyi.hotel.domain.HotelBillItem;
import com.ruoyi.hotel.service.IHotelBillItemService;

/**
 * 账单明细管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
@Service
public class HotelBillItemServiceImpl implements IHotelBillItemService 
{
    @Autowired
    private HotelBillItemMapper hotelBillItemMapper;

    /**
     * 查询账单明细管理
     * 
     * @param id 账单明细管理主键
     * @return 账单明细管理
     */
    @Override
    public HotelBillItem selectHotelBillItemById(Long id)
    {
        return hotelBillItemMapper.selectHotelBillItemById(id);
    }

    /**
     * 查询账单明细管理列表
     * 
     * @param hotelBillItem 账单明细管理
     * @return 账单明细管理
     */
    @Override
    public List<HotelBillItem> selectHotelBillItemList(HotelBillItem hotelBillItem)
    {
        return hotelBillItemMapper.selectHotelBillItemList(hotelBillItem);
    }

    /**
     * 新增账单明细管理
     * 
     * @param hotelBillItem 账单明细管理
     * @return 结果
     */
    @Override
    public int insertHotelBillItem(HotelBillItem hotelBillItem)
    {
        if (hotelBillItem.getBillId() == null)
        {
            hotelBillItem.setBillId(0L);
        }
        if (hotelBillItem.getQuantity() == null)
        {
            hotelBillItem.setQuantity(1L);
        }
        if (hotelBillItem.getAmount() == null && hotelBillItem.getUnitPrice() != null)
        {
            hotelBillItem.setAmount(hotelBillItem.getUnitPrice().multiply(BigDecimal.valueOf(hotelBillItem.getQuantity())));
        }
        if (hotelBillItem.getChargeDate() == null)
        {
            hotelBillItem.setChargeDate(DateUtils.getNowDate());
        }
        if (hotelBillItem.getDelFlag() == null || hotelBillItem.getDelFlag().isEmpty())
        {
            hotelBillItem.setDelFlag("0");
        }
        hotelBillItem.setCreateTime(DateUtils.getNowDate());
        return hotelBillItemMapper.insertHotelBillItem(hotelBillItem);
    }

    /**
     * 修改账单明细管理
     * 
     * @param hotelBillItem 账单明细管理
     * @return 结果
     */
    @Override
    public int updateHotelBillItem(HotelBillItem hotelBillItem)
    {
        hotelBillItem.setUpdateTime(DateUtils.getNowDate());
        return hotelBillItemMapper.updateHotelBillItem(hotelBillItem);
    }

    /**
     * 批量删除账单明细管理
     * 
     * @param ids 需要删除的账单明细管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelBillItemByIds(Long[] ids)
    {
        return hotelBillItemMapper.deleteHotelBillItemByIds(ids);
    }

    /**
     * 删除账单明细管理信息
     * 
     * @param id 账单明细管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelBillItemById(Long id)
    {
        return hotelBillItemMapper.deleteHotelBillItemById(id);
    }
}
