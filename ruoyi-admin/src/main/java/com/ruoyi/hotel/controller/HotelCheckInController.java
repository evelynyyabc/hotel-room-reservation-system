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
import com.ruoyi.hotel.domain.HotelCheckIn;
import com.ruoyi.hotel.service.IHotelCheckInService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 入住登记管理Controller
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
@RestController
@RequestMapping("/hotel/checkIn")
public class HotelCheckInController extends BaseController
{
    @Autowired
    private IHotelCheckInService hotelCheckInService;

    /**
     * 查询入住登记管理列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:checkIn:list')")
    @GetMapping("/list")
    public TableDataInfo list(HotelCheckIn hotelCheckIn)
    {
        startPage();
        List<HotelCheckIn> list = hotelCheckInService.selectHotelCheckInList(hotelCheckIn);
        return getDataTable(list);
    }

    /**
     * 导出入住登记管理列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:checkIn:export')")
    @Log(title = "入住登记管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HotelCheckIn hotelCheckIn)
    {
        List<HotelCheckIn> list = hotelCheckInService.selectHotelCheckInList(hotelCheckIn);
        ExcelUtil<HotelCheckIn> util = new ExcelUtil<HotelCheckIn>(HotelCheckIn.class);
        util.exportExcel(response, list, "入住登记管理数据");
    }

    /**
     * 获取入住登记管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:checkIn:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(hotelCheckInService.selectHotelCheckInById(id));
    }

    /**
     * 新增入住登记管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:checkIn:add')")
    @Log(title = "入住登记管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HotelCheckIn hotelCheckIn)
    {
        return toAjax(hotelCheckInService.insertHotelCheckIn(hotelCheckIn));
    }

    /**
     * 修改入住登记管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:checkIn:edit')")
    @Log(title = "入住登记管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HotelCheckIn hotelCheckIn)
    {
        return toAjax(hotelCheckInService.updateHotelCheckIn(hotelCheckIn));
    }

    /**
     * 删除入住登记管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:checkIn:remove')")
    @Log(title = "入住登记管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(hotelCheckInService.deleteHotelCheckInByIds(ids));
    }
}
