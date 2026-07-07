package com.ruoyi.hotel.service.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.hotel.domain.HotelBill;
import com.ruoyi.hotel.domain.HotelCheckIn;
import com.ruoyi.hotel.domain.HotelReservation;
import com.ruoyi.hotel.domain.HotelRoom;
import com.ruoyi.hotel.domain.HotelRoomType;
import com.ruoyi.hotel.mapper.HotelBillMapper;
import com.ruoyi.hotel.mapper.HotelCheckInMapper;
import com.ruoyi.hotel.mapper.HotelReservationMapper;
import com.ruoyi.hotel.mapper.HotelRoomMapper;
import com.ruoyi.hotel.mapper.HotelRoomTypeMapper;
import com.ruoyi.hotel.service.IHotelWorkflowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 酒店预订、入住、退房、清洁的最小业务闭环。
 */
@Service
public class HotelWorkflowServiceImpl implements IHotelWorkflowService
{
    @Autowired
    private HotelReservationMapper hotelReservationMapper;

    @Autowired
    private HotelCheckInMapper hotelCheckInMapper;

    @Autowired
    private HotelRoomMapper hotelRoomMapper;

    @Autowired
    private HotelRoomTypeMapper hotelRoomTypeMapper;

    @Autowired
    private HotelBillMapper hotelBillMapper;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long checkInFromReservation(Long reservationId, BigDecimal depositAmount)
    {
        HotelReservation reservation = hotelReservationMapper.selectHotelReservationById(reservationId);
        if (reservation == null)
        {
            throw new RuntimeException("预订记录不存在");
        }
        if ("2".equals(reservation.getStatus()))
        {
            throw new RuntimeException("该预订已转入住，不能重复办理");
        }
        if ("3".equals(reservation.getStatus()) || "4".equals(reservation.getStatus()))
        {
            throw new RuntimeException("已取消或No-Show的预订不能办理入住");
        }
        HotelRoom room = reservation.getRoomId() == null
                ? selectAvailableRoom(reservation.getRoomTypeId())
                : hotelRoomMapper.selectHotelRoomById(reservation.getRoomId());
        if (room == null)
        {
            throw new RuntimeException("当前房型暂无可入住房间，请先新增空闲房间或调整房态");
        }
        if (!reservation.getRoomTypeId().equals(room.getRoomTypeId()))
        {
            throw new RuntimeException("预订房型与所选房间房型不一致");
        }
        if ("2".equals(room.getRoomStatus()) || "4".equals(room.getRoomStatus()) || "5".equals(room.getRoomStatus()))
        {
            throw new RuntimeException("房间当前不可入住，请检查房态");
        }

        HotelRoomType roomType = hotelRoomTypeMapper.selectHotelRoomTypeById(reservation.getRoomTypeId());
        BigDecimal pricePerNight = roomType == null || roomType.getBasePrice() == null
                ? BigDecimal.ZERO : roomType.getBasePrice();
        BigDecimal deposit = depositAmount == null ? BigDecimal.ZERO : depositAmount;
        Long nights = reservation.getNights() == null || reservation.getNights() <= 0
                ? daysBetween(reservation.getCheckInDate(), reservation.getCheckOutDate()) : reservation.getNights();
        BigDecimal roomCharge = pricePerNight.multiply(BigDecimal.valueOf(nights));

        HotelCheckIn checkIn = new HotelCheckIn();
        checkIn.setCheckInCode("CI" + DateUtils.dateTimeNow());
        checkIn.setReservationId(reservation.getId());
        checkIn.setCustomerId(reservation.getCustomerId());
        checkIn.setRoomId(room.getId());
        checkIn.setRoomTypeId(reservation.getRoomTypeId());
        checkIn.setCheckInDate(new Date());
        checkIn.setExpectedCheckOutDate(reservation.getCheckOutDate());
        checkIn.setNights(nights);
        checkIn.setPricePerNight(pricePerNight);
        checkIn.setDepositAmount(deposit);
        checkIn.setTotalRoomCharge(roomCharge);
        checkIn.setTotalExtraCharge(BigDecimal.ZERO);
        checkIn.setTotalAmount(roomCharge);
        checkIn.setHasRoomChange("0");
        checkIn.setStatus("0");
        checkIn.setDelFlag("0");
        checkIn.setCreateTime(DateUtils.getNowDate());
        hotelCheckInMapper.insertHotelCheckIn(checkIn);

        reservation.setStatus("2");
        reservation.setRoomId(room.getId());
        reservation.setUpdateTime(DateUtils.getNowDate());
        hotelReservationMapper.updateHotelReservation(reservation);

        room.setRoomStatus("2");
        room.setUpdateTime(DateUtils.getNowDate());
        hotelRoomMapper.updateHotelRoom(room);
        return checkIn.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long checkout(Long checkInId, String paymentMethod)
    {
        HotelCheckIn checkIn = hotelCheckInMapper.selectHotelCheckInById(checkInId);
        if (checkIn == null)
        {
            throw new RuntimeException("入住记录不存在");
        }
        if ("1".equals(checkIn.getStatus()) || "2".equals(checkIn.getStatus()))
        {
            throw new RuntimeException("该入住记录已退房，不能重复结算");
        }

        BigDecimal roomCharge = checkIn.getTotalRoomCharge() == null
                ? checkIn.getPricePerNight().multiply(BigDecimal.valueOf(checkIn.getNights()))
                : checkIn.getTotalRoomCharge();
        BigDecimal extraCharge = queryExtraCharge(checkInId);
        BigDecimal totalAmount = roomCharge.add(extraCharge);
        BigDecimal deposit = checkIn.getDepositAmount() == null ? BigDecimal.ZERO : checkIn.getDepositAmount();
        BigDecimal actualPayment = totalAmount.subtract(deposit).max(BigDecimal.ZERO);
        BigDecimal depositReturned = deposit.subtract(totalAmount).max(BigDecimal.ZERO);

        checkIn.setActualCheckOutDate(new Date());
        checkIn.setTotalRoomCharge(roomCharge);
        checkIn.setTotalExtraCharge(extraCharge);
        checkIn.setTotalAmount(totalAmount);
        checkIn.setDepositReturned(depositReturned);
        checkIn.setStatus("1");
        checkIn.setUpdateTime(DateUtils.getNowDate());
        hotelCheckInMapper.updateHotelCheckIn(checkIn);

        HotelBill bill = new HotelBill();
        bill.setBillCode("BILL" + DateUtils.dateTimeNow());
        bill.setCheckInId(checkIn.getId());
        bill.setCustomerId(checkIn.getCustomerId());
        bill.setRoomId(checkIn.getRoomId());
        bill.setBillDate(new Date());
        bill.setRoomCharge(roomCharge);
        bill.setExtraCharge(extraCharge);
        bill.setTotalAmount(totalAmount);
        bill.setDepositPaid(deposit);
        bill.setDepositReturned(depositReturned);
        bill.setActualPayment(actualPayment);
        bill.setPaymentMethod(paymentMethod == null || paymentMethod.isEmpty() ? "cash" : paymentMethod);
        bill.setInvoiceStatus("0");
        bill.setStatus("1");
        bill.setDelFlag("0");
        bill.setCreateTime(DateUtils.getNowDate());
        hotelBillMapper.insertHotelBill(bill);
        jdbcTemplate.update(
                "update hotel_bill_item set bill_id = ?, update_time = ? "
                        + "where del_flag = '0' and check_in_id = ? and (bill_id = 0 or bill_id is null)",
                bill.getId(),
                DateUtils.getNowDate(),
                checkIn.getId());

        HotelRoom room = hotelRoomMapper.selectHotelRoomById(checkIn.getRoomId());
        if (room != null)
        {
            room.setRoomStatus("5");
            room.setUpdateTime(DateUtils.getNowDate());
            hotelRoomMapper.updateHotelRoom(room);
            createCleaningTask(room);
        }
        return bill.getId();
    }

    private BigDecimal queryExtraCharge(Long checkInId)
    {
        BigDecimal amount = jdbcTemplate.queryForObject(
                "select coalesce(sum(amount), 0) from hotel_bill_item where del_flag = '0' and check_in_id = ?",
                BigDecimal.class,
                checkInId);
        return amount == null ? BigDecimal.ZERO : amount;
    }

    private HotelRoom selectAvailableRoom(Long roomTypeId)
    {
        Long roomId = jdbcTemplate.query(
                "select id from hotel_room "
                        + "where del_flag = '0' and room_type_id = ? and room_status = '0' "
                        + "order by floor asc, room_number asc limit 1",
                rs -> rs.next() ? rs.getLong("id") : null,
                roomTypeId);
        return roomId == null ? null : hotelRoomMapper.selectHotelRoomById(roomId);
    }

    private void createCleaningTask(HotelRoom room)
    {
        jdbcTemplate.update(
                "insert into hotel_cleaning_task "
                        + "(task_code, room_id, room_number, floor, source, task_status, create_time, del_flag) "
                        + "values (?, ?, ?, ?, 'auto', '0', ?, '0')",
                "CL" + DateUtils.dateTimeNow(),
                room.getId(),
                room.getRoomNumber(),
                room.getFloor(),
                DateUtils.getNowDate());
    }

    private Long daysBetween(Date start, Date end)
    {
        if (start == null || end == null)
        {
            return 1L;
        }
        LocalDate startDate = start.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate endDate = end.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        long days = ChronoUnit.DAYS.between(startDate, endDate);
        return days <= 0 ? 1L : days;
    }
}
