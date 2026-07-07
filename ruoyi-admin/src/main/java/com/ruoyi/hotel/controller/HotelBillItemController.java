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
import com.ruoyi.hotel.domain.HotelBillItem;
import com.ruoyi.hotel.service.IHotelBillItemService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 账单明细管理Controller
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
@RestController
@RequestMapping("/hotel/billItem")
public class HotelBillItemController extends BaseController
{
    @Autowired
    private IHotelBillItemService hotelBillItemService;

    /**
     * 查询账单明细管理列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:billItem:list')")
    @GetMapping("/list")
    public TableDataInfo list(HotelBillItem hotelBillItem)
    {
        startPage();
        List<HotelBillItem> list = hotelBillItemService.selectHotelBillItemList(hotelBillItem);
        return getDataTable(list);
    }

    /**
     * 导出账单明细管理列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:billItem:export')")
    @Log(title = "账单明细管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HotelBillItem hotelBillItem)
    {
        List<HotelBillItem> list = hotelBillItemService.selectHotelBillItemList(hotelBillItem);
        ExcelUtil<HotelBillItem> util = new ExcelUtil<HotelBillItem>(HotelBillItem.class);
        util.exportExcel(response, list, "账单明细管理数据");
    }

    /**
     * 获取账单明细管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:billItem:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(hotelBillItemService.selectHotelBillItemById(id));
    }

    /**
     * 新增账单明细管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:billItem:add')")
    @Log(title = "账单明细管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HotelBillItem hotelBillItem)
    {
        return toAjax(hotelBillItemService.insertHotelBillItem(hotelBillItem));
    }

    /**
     * 修改账单明细管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:billItem:edit')")
    @Log(title = "账单明细管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HotelBillItem hotelBillItem)
    {
        return toAjax(hotelBillItemService.updateHotelBillItem(hotelBillItem));
    }

    /**
     * 删除账单明细管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:billItem:remove')")
    @Log(title = "账单明细管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(hotelBillItemService.deleteHotelBillItemByIds(ids));
    }
}
