package com.ruoyi.web.controller.studyroom;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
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
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.Reservation;
import com.ruoyi.system.domain.ReservationDTO;
import com.ruoyi.system.service.IReservationService;
import java.util.Calendar;

import javax.servlet.http.HttpServletResponse;

/**
 * 预约管理Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/studyroom/reservation")
public class ReservationController extends BaseController
{
    @Autowired
    private IReservationService reservationService;

    /**
     * 查询预约列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:reservation:list')")
    @GetMapping("/list")
    public TableDataInfo list(Reservation reservation)
    {
        startPage();
        List<Reservation> list = reservationService.selectReservationList(reservation);
        return getDataTable(list);
    }

    /**
     * 查询我的预约列表
     */
    @GetMapping("/my")
    public TableDataInfo myReservations(Reservation reservation)
    {
        startPage();
        reservation.setUserId(getUserId());
        List<Reservation> list = reservationService.selectReservationList(reservation);
        return getDataTable(list);
    }

    /**
     * 导出预约列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:reservation:export')")
    @Log(title = "预约管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Reservation reservation)
    {
        List<Reservation> list = reservationService.selectReservationList(reservation);
        ExcelUtil<Reservation> util = new ExcelUtil<Reservation>(Reservation.class);
        util.exportExcel(response, list, "预约数据");
    }

    /**
     * 获取预约详细信息
     */
    @PreAuthorize("@ss.hasPermi('studyroom:reservation:query')")
    @GetMapping(value = "/{reservationId}")
    public AjaxResult getInfo(@PathVariable Long reservationId)
    {
        return success(reservationService.selectReservationById(reservationId));
    }

    /**
     * 创建预约（支持JSON格式）
     */
    @Log(title = "预约管理", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult createWithJson(@RequestBody ReservationDTO dto)
    {
        Long userId = getUserId();

        // 合并日期和时间
        Calendar startCal = Calendar.getInstance();
        startCal.setTime(dto.getReservationDate());
        Calendar startTime = Calendar.getInstance();
        startTime.setTime(dto.getStartTime());

        startCal.set(Calendar.HOUR_OF_DAY, startTime.get(Calendar.HOUR_OF_DAY));
        startCal.set(Calendar.MINUTE, startTime.get(Calendar.MINUTE));
        startCal.set(Calendar.SECOND, 0);
        Date startDateTime = startCal.getTime();

        Calendar endCal = Calendar.getInstance();
        endCal.setTime(dto.getReservationDate());
        Calendar endTime = Calendar.getInstance();
        endTime.setTime(dto.getEndTime());

        endCal.set(Calendar.HOUR_OF_DAY, endTime.get(Calendar.HOUR_OF_DAY));
        endCal.set(Calendar.MINUTE, endTime.get(Calendar.MINUTE));
        endCal.set(Calendar.SECOND, 0);
        Date endDateTime = endCal.getTime();

        if (!reservationService.checkSeatAvailable(dto.getSeatId(), startDateTime, endDateTime))
        {
            return error("该座位在所选时间段已被预约");
        }
        Reservation reservation = reservationService.createReservation(userId, dto.getSeatId(), startDateTime, endDateTime);
        return success(reservation);
    }

    /**
     * 创建预约
     */
    @Log(title = "预约管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult create(@RequestParam Long seatId,
                            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startTime,
                            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime)
    {
        Long userId = getUserId();
        if (!reservationService.checkSeatAvailable(seatId, startTime, endTime))
        {
            return error("该座位在所选时间段已被预约");
        }
        Reservation reservation = reservationService.createReservation(userId, seatId, startTime, endTime);
        return success(reservation);
    }

    /**
     * 取消预约
     */
    @Log(title = "预约管理", businessType = BusinessType.UPDATE)
    @PutMapping("/cancel/{reservationId}")
    public AjaxResult cancel(@PathVariable Long reservationId, @RequestBody(required = false) String cancelReason)
    {
        Reservation reservation = reservationService.selectReservationById(reservationId);
        if (reservation == null)
        {
            return error("预约不存在");
        }
        if (!reservation.getUserId().equals(getUserId()))
        {
            return error("只能取消自己的预约");
        }
        return toAjax(reservationService.cancelReservation(reservationId, cancelReason));
    }

    /**
     * 签到
     */
    @Log(title = "预约管理", businessType = BusinessType.UPDATE)
    @PutMapping("/checkin/{reservationId}")
    public AjaxResult checkin(@PathVariable Long reservationId)
    {
        Reservation reservation = reservationService.selectReservationById(reservationId);
        if (reservation == null)
        {
            return error("预约不存在");
        }
        if (!reservation.getUserId().equals(getUserId()))
        {
            return error("只能为自己签到");
        }
        return toAjax(reservationService.checkinReservation(reservationId));
    }

    /**
     * 签退
     */
    @Log(title = "预约管理", businessType = BusinessType.UPDATE)
    @PutMapping("/checkout/{reservationId}")
    public AjaxResult checkout(@PathVariable Long reservationId)
    {
        Reservation reservation = reservationService.selectReservationById(reservationId);
        if (reservation == null)
        {
            return error("预约不存在");
        }
        if (!reservation.getUserId().equals(getUserId()))
        {
            return error("只能为自己签退");
        }
        return toAjax(reservationService.checkoutReservation(reservationId));
    }

    /**
     * 检查座位是否可预约（支持JSON格式）
     */
    @PostMapping("/checkAvailable")
    public AjaxResult checkAvailableWithJson(@RequestBody ReservationDTO dto)
    {
        // 合并日期和时间
        Calendar startCal = Calendar.getInstance();
        startCal.setTime(dto.getReservationDate());
        Calendar startTime = Calendar.getInstance();
        startTime.setTime(dto.getStartTime());

        startCal.set(Calendar.HOUR_OF_DAY, startTime.get(Calendar.HOUR_OF_DAY));
        startCal.set(Calendar.MINUTE, startTime.get(Calendar.MINUTE));
        startCal.set(Calendar.SECOND, 0);
        Date startDateTime = startCal.getTime();

        Calendar endCal = Calendar.getInstance();
        endCal.setTime(dto.getReservationDate());
        Calendar endTime = Calendar.getInstance();
        endTime.setTime(dto.getEndTime());

        endCal.set(Calendar.HOUR_OF_DAY, endTime.get(Calendar.HOUR_OF_DAY));
        endCal.set(Calendar.MINUTE, endTime.get(Calendar.MINUTE));
        endCal.set(Calendar.SECOND, 0);
        Date endDateTime = endCal.getTime();

        boolean available = reservationService.checkSeatAvailable(dto.getSeatId(), startDateTime, endDateTime);
        return success(available);
    }

    /**
     * 检查座位是否可预约
     */
    @GetMapping("/checkAvailable")
    public AjaxResult checkAvailable(@RequestParam Long seatId,
                                      @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startTime,
                                      @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime)
    {
        boolean available = reservationService.checkSeatAvailable(seatId, startTime, endTime);
        return success(available);
    }

    /**
     * 删除预约
     */
    @PreAuthorize("@ss.hasPermi('studyroom:reservation:remove')")
    @Log(title = "预约管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{reservationIds}")
    public AjaxResult remove(@PathVariable Long[] reservationIds)
    {
        return toAjax(reservationService.deleteReservationByIds(reservationIds));
    }
}
