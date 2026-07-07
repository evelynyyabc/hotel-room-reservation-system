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
import com.ruoyi.hotel.domain.HotelReservation;
import com.ruoyi.hotel.service.IHotelReservationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 客房预订管理Controller
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
@RestController
@RequestMapping("/hotel/reservation")
public class HotelReservationController extends BaseController
{
    @Autowired
    private IHotelReservationService hotelReservationService;

    /**
     * 查询客房预订管理列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:reservation:list')")
    @GetMapping("/list")
    public TableDataInfo list(HotelReservation hotelReservation)
    {
        startPage();
        List<HotelReservation> list = hotelReservationService.selectHotelReservationList(hotelReservation);
        return getDataTable(list);
    }

    /**
     * 导出客房预订管理列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:reservation:export')")
    @Log(title = "客房预订管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HotelReservation hotelReservation)
    {
        List<HotelReservation> list = hotelReservationService.selectHotelReservationList(hotelReservation);
        ExcelUtil<HotelReservation> util = new ExcelUtil<HotelReservation>(HotelReservation.class);
        util.exportExcel(response, list, "客房预订管理数据");
    }

    /**
     * 获取客房预订管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:reservation:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(hotelReservationService.selectHotelReservationById(id));
    }

    /**
     * 新增客房预订管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:reservation:add')")
    @Log(title = "客房预订管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HotelReservation hotelReservation)
    {
        return toAjax(hotelReservationService.insertHotelReservation(hotelReservation));
    }

    /**
     * 修改客房预订管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:reservation:edit')")
    @Log(title = "客房预订管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HotelReservation hotelReservation)
    {
        return toAjax(hotelReservationService.updateHotelReservation(hotelReservation));
    }

    /**
     * 删除客房预订管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:reservation:remove')")
    @Log(title = "客房预订管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(hotelReservationService.deleteHotelReservationByIds(ids));
    }
}
