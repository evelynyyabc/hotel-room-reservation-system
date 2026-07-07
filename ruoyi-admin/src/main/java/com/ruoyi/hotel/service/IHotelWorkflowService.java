package com.ruoyi.hotel.service;

import java.math.BigDecimal;

/**
 * 酒店核心业务闭环服务。
 */
public interface IHotelWorkflowService
{
    /**
     * 将预订转为入住记录。
     *
     * @param reservationId 预订ID
     * @param depositAmount 押金金额
     * @return 新增入住记录ID
     */
    Long checkInFromReservation(Long reservationId, BigDecimal depositAmount);

    /**
     * 办理退房结算，生成账单和清洁任务。
     *
     * @param checkInId 入住记录ID
     * @param paymentMethod 支付方式
     * @return 新增账单ID
     */
    Long checkout(Long checkInId, String paymentMethod);
}
