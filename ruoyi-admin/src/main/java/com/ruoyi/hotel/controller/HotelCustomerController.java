package com.ruoyi.hotel.controller;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.hotel.domain.HotelCustomer;
import com.ruoyi.hotel.service.IHotelCustomerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 客户信息管理Controller
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
@RestController
@RequestMapping("/hotel/customer")
public class HotelCustomerController extends BaseController
{
    @Autowired
    private IHotelCustomerService hotelCustomerService;

    /**
     * 查询客户信息管理列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:customer:list')")
    @GetMapping("/list")
    public TableDataInfo list(HotelCustomer hotelCustomer)
    {
        startPage();
        List<HotelCustomer> list = hotelCustomerService.selectHotelCustomerList(hotelCustomer);
        return getDataTable(list);
    }

    /**
     * 导出客户信息管理列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:customer:export')")
    @Log(title = "客户信息管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HotelCustomer hotelCustomer)
    {
        List<HotelCustomer> list = hotelCustomerService.selectHotelCustomerList(hotelCustomer);
        ExcelUtil<HotelCustomer> util = new ExcelUtil<HotelCustomer>(HotelCustomer.class);
        util.exportExcel(response, list, "客户信息管理数据");
    }

    /**
     * 获取客户信息管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:customer:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(hotelCustomerService.selectHotelCustomerById(id));
    }

    /**
     * 新增客户信息管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:customer:add')")
    @Log(title = "客户信息管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HotelCustomer hotelCustomer)
    {
        return toAjax(hotelCustomerService.insertHotelCustomer(hotelCustomer));
    }

    /**
     * 修改客户信息管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:customer:edit')")
    @Log(title = "客户信息管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HotelCustomer hotelCustomer)
    {
        return toAjax(hotelCustomerService.updateHotelCustomer(hotelCustomer));
    }

    /**
     * 删除客户信息管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:customer:remove')")
    @Log(title = "客户信息管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(hotelCustomerService.deleteHotelCustomerByIds(ids));
    }
}
