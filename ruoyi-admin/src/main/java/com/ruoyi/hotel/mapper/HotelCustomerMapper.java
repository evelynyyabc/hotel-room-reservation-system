package com.ruoyi.hotel.mapper;

import java.util.List;
import com.ruoyi.hotel.domain.HotelCustomer;

/**
 * 客户信息管理Mapper接口
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
public interface HotelCustomerMapper 
{
    /**
     * 查询客户信息管理
     * 
     * @param id 客户信息管理主键
     * @return 客户信息管理
     */
    public HotelCustomer selectHotelCustomerById(Long id);

    /**
     * 查询客户信息管理列表
     * 
     * @param hotelCustomer 客户信息管理
     * @return 客户信息管理集合
     */
    public List<HotelCustomer> selectHotelCustomerList(HotelCustomer hotelCustomer);

    /**
     * 新增客户信息管理
     * 
     * @param hotelCustomer 客户信息管理
     * @return 结果
     */
    public int insertHotelCustomer(HotelCustomer hotelCustomer);

    /**
     * 修改客户信息管理
     * 
     * @param hotelCustomer 客户信息管理
     * @return 结果
     */
    public int updateHotelCustomer(HotelCustomer hotelCustomer);

    /**
     * 删除客户信息管理
     * 
     * @param id 客户信息管理主键
     * @return 结果
     */
    public int deleteHotelCustomerById(Long id);

    /**
     * 批量删除客户信息管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHotelCustomerByIds(Long[] ids);
}
