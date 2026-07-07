package com.ruoyi.hotel.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.hotel.domain.HotelCleaningTask;
import com.ruoyi.hotel.service.IHotelCleaningTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hotel/cleaningTask")
public class HotelCleaningTaskController extends BaseController
{
    @Autowired
    private IHotelCleaningTaskService hotelCleaningTaskService;

    @PreAuthorize("@ss.hasPermi('hotel:cleaningTask:list')")
    @GetMapping("/list")
    public TableDataInfo list(HotelCleaningTask hotelCleaningTask)
    {
        startPage();
        List<HotelCleaningTask> list = hotelCleaningTaskService.selectHotelCleaningTaskList(hotelCleaningTask);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('hotel:cleaningTask:export')")
    @Log(title = "清洁任务管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HotelCleaningTask hotelCleaningTask)
    {
        List<HotelCleaningTask> list = hotelCleaningTaskService.selectHotelCleaningTaskList(hotelCleaningTask);
        ExcelUtil<HotelCleaningTask> util = new ExcelUtil<HotelCleaningTask>(HotelCleaningTask.class);
        util.exportExcel(response, list, "清洁任务管理数据");
    }

    @PreAuthorize("@ss.hasPermi('hotel:cleaningTask:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(hotelCleaningTaskService.selectHotelCleaningTaskById(id));
    }

    @PreAuthorize("@ss.hasPermi('hotel:cleaningTask:add')")
    @Log(title = "清洁任务管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HotelCleaningTask hotelCleaningTask)
    {
        return toAjax(hotelCleaningTaskService.insertHotelCleaningTask(hotelCleaningTask));
    }

    @PreAuthorize("@ss.hasPermi('hotel:cleaningTask:edit')")
    @Log(title = "清洁任务管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HotelCleaningTask hotelCleaningTask)
    {
        return toAjax(hotelCleaningTaskService.updateHotelCleaningTask(hotelCleaningTask));
    }

    @PreAuthorize("@ss.hasPermi('hotel:cleaningTask:remove')")
    @Log(title = "清洁任务管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(hotelCleaningTaskService.deleteHotelCleaningTaskByIds(ids));
    }

    @PreAuthorize("@ss.hasPermi('hotel:cleaningTask:edit')")
    @Log(title = "开始清洁", businessType = BusinessType.UPDATE)
    @PostMapping("/{id}/start")
    public AjaxResult start(@PathVariable Long id)
    {
        return toAjax(hotelCleaningTaskService.startCleaning(id));
    }

    @PreAuthorize("@ss.hasPermi('hotel:cleaningTask:edit')")
    @Log(title = "完成清洁", businessType = BusinessType.UPDATE)
    @PostMapping("/{id}/complete")
    public AjaxResult complete(@PathVariable Long id)
    {
        return toAjax(hotelCleaningTaskService.completeCleaning(id));
    }

    @PreAuthorize("@ss.hasPermi('hotel:cleaningTask:edit')")
    @Log(title = "检查通过", businessType = BusinessType.UPDATE)
    @PostMapping("/{id}/approve")
    public AjaxResult approve(@PathVariable Long id)
    {
        return toAjax(hotelCleaningTaskService.approveCleaning(id));
    }

    @PreAuthorize("@ss.hasPermi('hotel:cleaningTask:edit')")
    @Log(title = "清洁驳回", businessType = BusinessType.UPDATE)
    @PostMapping("/{id}/reject")
    public AjaxResult reject(@PathVariable Long id, @RequestParam(required = false) String rejectReason)
    {
        return toAjax(hotelCleaningTaskService.rejectCleaning(id, rejectReason));
    }
}
