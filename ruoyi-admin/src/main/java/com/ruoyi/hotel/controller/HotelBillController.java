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
import com.ruoyi.hotel.domain.HotelBill;
import com.ruoyi.hotel.service.IHotelBillService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 账单管理Controller
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
@RestController
@RequestMapping("/hotel/bill")
public class HotelBillController extends BaseController
{
    @Autowired
    private IHotelBillService hotelBillService;

    /**
     * 查询账单管理列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:bill:list')")
    @GetMapping("/list")
    public TableDataInfo list(HotelBill hotelBill)
    {
        startPage();
        List<HotelBill> list = hotelBillService.selectHotelBillList(hotelBill);
        return getDataTable(list);
    }

    /**
     * 导出账单管理列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:bill:export')")
    @Log(title = "账单管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HotelBill hotelBill)
    {
        List<HotelBill> list = hotelBillService.selectHotelBillList(hotelBill);
        ExcelUtil<HotelBill> util = new ExcelUtil<HotelBill>(HotelBill.class);
        util.exportExcel(response, list, "账单管理数据");
    }

    /**
     * 获取账单管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:bill:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(hotelBillService.selectHotelBillById(id));
    }

    /**
     * 新增账单管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:bill:add')")
    @Log(title = "账单管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HotelBill hotelBill)
    {
        return toAjax(hotelBillService.insertHotelBill(hotelBill));
    }

    /**
     * 修改账单管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:bill:edit')")
    @Log(title = "账单管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HotelBill hotelBill)
    {
        return toAjax(hotelBillService.updateHotelBill(hotelBill));
    }

    /**
     * 删除账单管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:bill:remove')")
    @Log(title = "账单管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(hotelBillService.deleteHotelBillByIds(ids));
    }
}
