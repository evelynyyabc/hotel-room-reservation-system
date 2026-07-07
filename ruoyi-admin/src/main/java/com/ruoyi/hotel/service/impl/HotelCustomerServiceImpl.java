package com.ruoyi.hotel.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.hotel.mapper.HotelCustomerMapper;
import com.ruoyi.hotel.domain.HotelCustomer;
import com.ruoyi.hotel.service.IHotelCustomerService;

/**
 * 客户信息管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
@Service
public class HotelCustomerServiceImpl implements IHotelCustomerService 
{
    @Autowired
    private HotelCustomerMapper hotelCustomerMapper;

    /**
     * 查询客户信息管理
     * 
     * @param id 客户信息管理主键
     * @return 客户信息管理
     */
    @Override
    public HotelCustomer selectHotelCustomerById(Long id)
    {
        return hotelCustomerMapper.selectHotelCustomerById(id);
    }

    /**
     * 查询客户信息管理列表
     * 
     * @param hotelCustomer 客户信息管理
     * @return 客户信息管理
     */
    @Override
    public List<HotelCustomer> selectHotelCustomerList(HotelCustomer hotelCustomer)
    {
        return hotelCustomerMapper.selectHotelCustomerList(hotelCustomer);
    }

    /**
     * 新增客户信息管理
     * 
     * @param hotelCustomer 客户信息管理
     * @return 结果
     */
    @Override
    public int insertHotelCustomer(HotelCustomer hotelCustomer)
    {
        hotelCustomer.setCreateTime(DateUtils.getNowDate());
        return hotelCustomerMapper.insertHotelCustomer(hotelCustomer);
    }

    /**
     * 修改客户信息管理
     * 
     * @param hotelCustomer 客户信息管理
     * @return 结果
     */
    @Override
    public int updateHotelCustomer(HotelCustomer hotelCustomer)
    {
        hotelCustomer.setUpdateTime(DateUtils.getNowDate());
        return hotelCustomerMapper.updateHotelCustomer(hotelCustomer);
    }

    /**
     * 批量删除客户信息管理
     * 
     * @param ids 需要删除的客户信息管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelCustomerByIds(Long[] ids)
    {
        return hotelCustomerMapper.deleteHotelCustomerByIds(ids);
    }

    /**
     * 删除客户信息管理信息
     * 
     * @param id 客户信息管理主键
     * @return 结果
     */
    @Override
    public int deleteHotelCustomerById(Long id)
    {
        return hotelCustomerMapper.deleteHotelCustomerById(id);
    }
}
