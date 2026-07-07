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
import com.ruoyi.hotel.domain.HotelOcrRecord;
import com.ruoyi.hotel.service.IHotelOcrRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 图片识别管理Controller
 * 
 * @author ruoyi
 * @date 2026-07-03
 */
@RestController
@RequestMapping("/hotel/ocrRecord")
public class HotelOcrRecordController extends BaseController
{
    @Autowired
    private IHotelOcrRecordService hotelOcrRecordService;

    /**
     * 查询图片识别管理列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:ocrRecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(HotelOcrRecord hotelOcrRecord)
    {
        startPage();
        List<HotelOcrRecord> list = hotelOcrRecordService.selectHotelOcrRecordList(hotelOcrRecord);
        return getDataTable(list);
    }

    /**
     * 导出图片识别管理列表
     */
    @PreAuthorize("@ss.hasPermi('hotel:ocrRecord:export')")
    @Log(title = "图片识别管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HotelOcrRecord hotelOcrRecord)
    {
        List<HotelOcrRecord> list = hotelOcrRecordService.selectHotelOcrRecordList(hotelOcrRecord);
        ExcelUtil<HotelOcrRecord> util = new ExcelUtil<HotelOcrRecord>(HotelOcrRecord.class);
        util.exportExcel(response, list, "图片识别管理数据");
    }

    /**
     * 获取图片识别管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('hotel:ocrRecord:query')")
    @GetMapping(value = "/{ocrId}")
    public AjaxResult getInfo(@PathVariable("ocrId") Long ocrId)
    {
        return success(hotelOcrRecordService.selectHotelOcrRecordByOcrId(ocrId));
    }

    /**
     * 新增图片识别管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:ocrRecord:add')")
    @Log(title = "图片识别管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HotelOcrRecord hotelOcrRecord)
    {
        return toAjax(hotelOcrRecordService.insertHotelOcrRecord(hotelOcrRecord));
    }

    /**
     * 修改图片识别管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:ocrRecord:edit')")
    @Log(title = "图片识别管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HotelOcrRecord hotelOcrRecord)
    {
        return toAjax(hotelOcrRecordService.updateHotelOcrRecord(hotelOcrRecord));
    }

    /**
     * 删除图片识别管理
     */
    @PreAuthorize("@ss.hasPermi('hotel:ocrRecord:remove')")
    @Log(title = "图片识别管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ocrIds}")
    public AjaxResult remove(@PathVariable Long[] ocrIds)
    {
        return toAjax(hotelOcrRecordService.deleteHotelOcrRecordByOcrIds(ocrIds));
    }
}
