package com.ruoyi.hotel.controller;

import java.math.BigDecimal;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.hotel.service.IHotelWorkflowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 酒店核心业务闭环Controller。
 */
@RestController
@RequestMapping("/hotel/workflow")
public class HotelWorkflowController extends BaseController
{
    @Autowired
    private IHotelWorkflowService hotelWorkflowService;

    @PreAuthorize("@ss.hasPermi('hotel:reservation:edit')")
    @Log(title = "预订转入住", businessType = BusinessType.UPDATE)
    @PostMapping("/reservation/{reservationId}/checkIn")
    public AjaxResult checkInFromReservation(@PathVariable Long reservationId,
                                             @RequestParam(defaultValue = "0") BigDecimal depositAmount)
    {
        Long checkInId = hotelWorkflowService.checkInFromReservation(reservationId, depositAmount);
        return success("办理入住成功，入住记录ID：" + checkInId);
    }

    @PreAuthorize("@ss.hasPermi('hotel:checkIn:edit')")
    @Log(title = "退房结算", businessType = BusinessType.UPDATE)
    @PostMapping("/checkIn/{checkInId}/checkout")
    public AjaxResult checkout(@PathVariable Long checkInId,
                               @RequestParam(defaultValue = "cash") String paymentMethod)
    {
        Long billId = hotelWorkflowService.checkout(checkInId, paymentMethod);
        return success("退房结算成功，账单ID：" + billId);
    }
}
