package com.ruoyi.hotel.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.hotel.mapper.HotelBillMapper;
import com.ruoyi.hotel.domain.HotelBill;
import com.ruoyi.hotel.service.IHotelBillService;

/**
 * 账单管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
@Service
public class HotelBillServiceImpl implements IHotelBillService 
{
    @Autowired
    private HotelBillMapper hotelBillMapper;

    /**
     * 查询账单管理
     * 
     * @param id 账单管理主键
     * @return 账单管理
     */
    @Override
    public HotelBill selectHotelBillById(Long id)
    {
        return hotelBillMapper.selectHotelBillById(id);
    }

    /**
     * 查询账单管理列表
     * 
     * @param hotelBill 账单管理
     * @return 账单管理
     */
    @Override
    public List<HotelBill> selectHotelBillList(HotelBill hotelBill)
    {
        return hotelBillMapper.selectHotelBillList(hotelBill);
    }

    /**
     * 新增账单管理
     * 
     * @param hotelBill 账单管理
     * @return 结果
     */
    @Override
    public int insertHotelBill(HotelBill hotelBill)
    {
        hotelBill.setCreateTime(DateUtils.getNowDate());
        return hotelBillMapper.insertHotelBill(hotelBill);
    }

    /**
     * 修改账单管理
     * 
     * @param hotelBill 账单管理
     * @return 结果
     */
    @Override
    public int updateHotelBill(HotelBill hotelBill)
    {
        hotelBill.setUpdateTime(DateUtils.getNowDate());
        return hotelBillMapper.updateHotelBill(hotelBill);
    }

    /**
     * 批量删除账单管理
     * 
     * @param ids 需要删除的账单管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelBillByIds(Long[] ids)
    {
        return hotelBillMapper.deleteHotelBillByIds(ids);
    }

    /**
     * 删除账单管理信息
     * 
     * @param id 账单管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelBillById(Long id)
    {
        return hotelBillMapper.deleteHotelBillById(id);
    }
}
