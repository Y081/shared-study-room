package com.ruoyi.system.service.impl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.ruoyi.system.domain.PointsRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.system.domain.Reservation;
import com.ruoyi.system.domain.Seat;
import com.ruoyi.system.domain.UserPoints;
import com.ruoyi.system.mapper.PointsRecordMapper;
import com.ruoyi.system.mapper.ReservationMapper;
import com.ruoyi.system.mapper.SeatMapper;
import com.ruoyi.system.service.IReservationService;
import com.ruoyi.system.service.ISeatService;
import com.ruoyi.system.service.IUserPointsService;

/**
 * 座位预约记录Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class ReservationServiceImpl implements IReservationService
{
    @Autowired
    private ReservationMapper reservationMapper;

    @Autowired
    private SeatMapper seatMapper;

    @Autowired
    private ISeatService seatService;

    @Autowired
    private IUserPointsService userPointsService;

    @Autowired
    private PointsRecordMapper pointsRecordMapper;

    @Autowired
    private com.ruoyi.system.mapper.ReservationRuleMapper reservationRuleMapper;

    /**
     * 查询座位预约记录
     *
     * @param reservationId 预约ID
     * @return 座位预约记录
     */
    @Override
    public Reservation selectReservationById(Long reservationId)
    {
        return reservationMapper.selectReservationById(reservationId);
    }

    /**
     * 查询座位预约记录列表
     *
     * @param reservation 座位预约记录
     * @return 座位预约记录
     */
    @Override
    public List<Reservation> selectReservationList(Reservation reservation)
    {
        return reservationMapper.selectReservationList(reservation);
    }

    @Override
    public List<Reservation> selectUserReservations(Long userId) {
        return null;
    }

    /**
     * 新增座位预约记录
     *
     * @param reservation 座位预约记录
     * @return 结果
     */
    @Override
    @Transactional
    public int insertReservation(Reservation reservation)
    {
        return reservationMapper.insertReservation(reservation);
    }

    /**
     * 修改座位预约记录
     *
     * @param reservation 座位预约记录
     * @return 结果
     */
    @Override
    public int updateReservation(Reservation reservation)
    {
        return reservationMapper.updateReservation(reservation);
    }

    /**
     * 批量删除座位预约记录
     *
     * @param reservationIds 需要删除的预约ID
     * @return 结果
     */
    @Override
    public int deleteReservationByIds(Long[] reservationIds)
    {
        return reservationMapper.deleteReservationByIds(reservationIds);
    }

    /**
     * 删除座位预约记录信息
     *
     * @param reservationId 预约ID
     * @return 结果
     */
    @Override
    public int deleteReservationById(Long reservationId)
    {
        return reservationMapper.deleteReservationById(reservationId);
    }

    /**
     * 检查座位是否可预约
     *
     * @param seatId 座位ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return true可预约，false不可预约
     */
    @Override
    public boolean checkSeatAvailable(Long seatId, Date startTime, Date endTime)
    {
        int count = reservationMapper.checkSeatAvailable(seatId, startTime, endTime);
        return count == 0;
    }

    /**
     * 验证预约规则
     *
     * @param userId 用户ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 验证通过返回null，验证失败返回错误信息
     */
    @Override
    public String validateReservationRules(Long userId, Date startTime, Date endTime)
    {
        // 获取当前时间
        Date now = new Date();

        // 验证1：开始时间必须晚于当前时间
        if (startTime.before(now) || startTime.equals(now))
        {
            return "预约开始时间必须晚于当前时间";
        }

        // 验证2：结束时间必须晚于开始时间
        if (endTime.before(startTime) || endTime.equals(startTime))
        {
            return "结束时间必须晚于开始时间";
        }

        // 获取有效的预约规则
        com.ruoyi.system.domain.ReservationRule rule = new com.ruoyi.system.domain.ReservationRule();
        rule.setStatus("0"); // 只获取启用的规则
        List<com.ruoyi.system.domain.ReservationRule> rules = reservationRuleMapper.selectReservationRuleList(rule);

        if (rules == null || rules.isEmpty())
        {
            return null; // 没有配置规则则不限制
        }

        // 计算时间差
        long diffDays = (startTime.getTime() - now.getTime()) / (1000 * 60 * 60 * 24);
        long durationHours = (endTime.getTime() - startTime.getTime()) / (1000 * 60 * 60);

        // 遍历所有规则进行验证
        for (com.ruoyi.system.domain.ReservationRule r : rules)
        {
            // 验证预约时长规则 (ruleType = "1")
            if ("1".equals(r.getRuleType()))
            {
                // 检查最大预约天数
                if (r.getMaxDays() != null && r.getMaxDays() > 0)
                {
                    if (diffDays > r.getMaxDays())
                    {
                        return "预约时间不能超过" + r.getMaxDays() + "天后";
                    }
                }
                // 检查最大预约小时数
                if (r.getMaxHours() != null && r.getMaxHours() > 0)
                {
                    if (durationHours > r.getMaxHours())
                    {
                        return "单次预约时长不能超过" + r.getMaxHours() + "小时";
                    }
                }
            }

            // 验证预约次数规则 (ruleType = "2")
            if ("2".equals(r.getRuleType()))
            {
                if (r.getMaxDailyCount() != null && r.getMaxDailyCount() > 0)
                {
                    // 查询当天用户预约次数
                    Reservation query = new Reservation();
                    query.setUserId(userId);
                    query.setReservationDate(startTime);
                    List<Reservation> todayReservations = reservationMapper.selectReservationList(query);

                    int todayCount = todayReservations.size();
                    if (todayCount >= r.getMaxDailyCount())
                    {
                        return "每日预约次数不能超过" + r.getMaxDailyCount() + "次";
                    }
                }
            }
        }

        return null; // 验证通过
    }

    /**
     * 创建预约
     *
     * @param userId 用户ID
     * @param seatId 座位ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 预约记录
     */
    @Override
    @Transactional
    public Reservation createReservation(Long userId, Long seatId, Date startTime, Date endTime)
    {
        // 先验证预约规则
        String validationResult = validateReservationRules(userId, startTime, endTime);
        if (validationResult != null)
        {
            throw new RuntimeException(validationResult);
        }

        // 获取座位信息
        Seat seat = seatService.selectSeatById(seatId);
        if (seat == null)
        {
            throw new RuntimeException("座位不存在");
        }

        // 获取用户信息
        String userName = SecurityUtils.getUsername();

        // 生成预约编号
        String reservationNo = "RES" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + seatId;

        // 计算预约时长（分钟）
        long duration = (endTime.getTime() - startTime.getTime()) / (1000 * 60);

        // 创建预约记录
        Reservation reservation = new Reservation();
        reservation.setReservationNo(reservationNo);
        reservation.setUserId(userId);
        reservation.setUserName(userName);
        reservation.setSeatId(seatId);
        reservation.setSeatCode(seat.getSeatCode());
        reservation.setRoomId(seat.getRoomId());
        reservation.setReservationDate(startTime);
        reservation.setStartTime(startTime);
        reservation.setEndTime(endTime);
        reservation.setDuration((int) duration);
        reservation.setReservationStatus("0"); // 待签到
        reservation.setPointsChange(10); // 预约成功奖励10积分

        insertReservation(reservation);

        // 更新用户积分表 - 增加预约次数
        updateUserPointsReservation(userId, 10);

        return reservation;
    }

    /**
     * 更新用户预约次数和积分
     *
     * @param userId 用户ID
     * @param points 奖励积分
     */
    private void updateUserPointsReservation(Long userId, int points)
    {
        try {
            // 获取用户积分记录
            UserPoints userPoints = userPointsService.selectUserPointsByUserId(userId);

            if (userPoints == null) {
                // 如果不存在，创建新记录
                userPoints = new UserPoints();
                userPoints.setUserId(userId);
                userPoints.setTotalPoints(points);
                userPoints.setAvailablePoints(points);
                userPoints.setFrozenPoints(0);
                userPoints.setUserLevel(1);
                userPoints.setCheckinDays(0);
                userPoints.setContinuousDays(0);
                userPoints.setReservationCount(1);
                userPointsService.insertUserPoints(userPoints);
            } else {
                // 如果存在，更新预约次数和积分
                userPoints.setReservationCount(userPoints.getReservationCount() + 1);
                userPoints.setTotalPoints(userPoints.getTotalPoints() + points);
                userPoints.setAvailablePoints(userPoints.getAvailablePoints() + points);

                // 根据积分更新用户等级
                int totalPoints = userPoints.getTotalPoints();
                if (totalPoints >= 1000) {
                    userPoints.setUserLevel(5);
                } else if (totalPoints >= 500) {
                    userPoints.setUserLevel(4);
                } else if (totalPoints >= 200) {
                    userPoints.setUserLevel(3);
                } else if (totalPoints >= 100) {
                    userPoints.setUserLevel(2);
                }

                userPointsService.updateUserPoints(userPoints);
            }

            // 创建积分记录
            createPointsRecord(userId, points, userPoints.getTotalPoints() - points, userPoints.getTotalPoints(), "预约成功奖励");
        } catch (Exception e) {
            System.err.println("更新用户预约次数失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 创建积分记录
     *
     * @param userId 用户ID
     * @param points 积分数量
     * @param beforePoints 变更前积分
     * @param afterPoints 变更后积分
     * @param description 说明
     */
    private void createPointsRecord(Long userId, int points, int beforePoints, int afterPoints, String description)
    {
        try {
            PointsRecord record = new PointsRecord();
            record.setUserId(userId);
            record.setUserName(SecurityUtils.getUsername());
            record.setChangeType("1"); // 增加
            record.setChangePoints(points);
            record.setBeforePoints(beforePoints);
            record.setAfterPoints(afterPoints);
            record.setPointsSource("2"); // 预约
            record.setSourceDesc(description);
            pointsRecordMapper.insertPointsRecord(record);
        } catch (Exception e) {
            System.err.println("创建积分记录失败: " + e.getMessage());
        }
    }

    /**
     * 取消预约
     *
     * @param reservationId 预约ID
     * @param cancelReason 取消原因
     * @return 结果
     */
    @Override
    @Transactional
    public int cancelReservation(Long reservationId, String cancelReason)
    {
        Reservation reservation = new Reservation();
        reservation.setReservationId(reservationId);
        reservation.setReservationStatus("3"); // 已取消
        reservation.setCancelTime(new Date());
        reservation.setCancelReason(cancelReason);
        reservation.setPointsChange(-5); // 取消预约扣5积分

        return updateReservation(reservation);
    }

    /**
     * 用户签到
     *
     * @param reservationId 预约ID
     * @return 结果
     */
    @Override
    @Transactional
    public int checkinReservation(Long reservationId)
    {
        Reservation reservation = selectReservationById(reservationId);
        if (reservation == null)
        {
            throw new RuntimeException("预约不存在");
        }

        // 更新预约状态
        reservation.setReservationStatus("1"); // 已签到
        reservation.setCheckinTime(new Date());

        // 更新座位状态
        Seat seat = new Seat();
        seat.setSeatId(reservation.getSeatId());
        seat.setSeatStatus("2"); // 使用中
        seat.setCurrentUserId(reservation.getUserId());
        seat.setLastCheckinTime(new Date());
        seatService.updateSeatStatus(seat);

        return updateReservation(reservation);
    }

    /**
     * 用户签退
     *
     * @param reservationId 预约ID
     * @return 结果
     */
    @Override
    @Transactional
    public int checkoutReservation(Long reservationId)
    {
        Reservation reservation = selectReservationById(reservationId);
        if (reservation == null)
        {
            throw new RuntimeException("预约不存在");
        }

        Date checkoutTime = new Date();

        // 计算实际使用时长
        long actualDuration = 0;
        if (reservation.getCheckinTime() != null)
        {
            actualDuration = (checkoutTime.getTime() - reservation.getCheckinTime().getTime()) / (1000 * 60);
        }

        // 更新预约状态
        reservation.setReservationStatus("2"); // 已完成
        reservation.setCheckoutTime(checkoutTime);
        reservation.setActualDuration((int) actualDuration);

        // 更新座位状态
        Seat seat = new Seat();
        seat.setSeatId(reservation.getSeatId());
        seat.setSeatStatus("0"); // 空闲
        seat.setCurrentUserId(null);
        seatService.updateSeatStatus(seat);

        return updateReservation(reservation);
    }

    /**
     * 更新过期预约状态
     */
    @Override
    public void updateExpiredReservations()
    {
        reservationMapper.updateExpiredReservations();
    }
}
