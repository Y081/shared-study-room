package com.ruoyi.system.service;

import java.util.Date;
import java.util.List;
import com.ruoyi.system.domain.Reservation;

/**
 * 座位预约记录Service接口
 *
 * @author ruoyi
 */
public interface IReservationService
{
    /**
     * 查询座位预约记录
     *
     * @param reservationId 预约ID
     * @return 座位预约记录
     */
    public Reservation selectReservationById(Long reservationId);

    /**
     * 查询座位预约记录列表
     *
     * @param reservation 座位预约记录
     * @return 座位预约记录集合
     */
    public List<Reservation> selectReservationList(Reservation reservation);

    /**
     * 查询用户的预约记录
     *
     * @param userId 用户ID
     * @return 预约记录集合
     */
    public List<Reservation> selectUserReservations(Long userId);

    /**
     * 新增座位预约记录
     *
     * @param reservation 座位预约记录
     * @return 结果
     */
    public int insertReservation(Reservation reservation);

    /**
     * 修改座位预约记录
     *
     * @param reservation 座位预约记录
     * @return 结果
     */
    public int updateReservation(Reservation reservation);

    /**
     * 取消预约
     *
     * @param reservationId 预约ID
     * @param cancelReason 取消原因
     * @return 结果
     */
    public int cancelReservation(Long reservationId, String cancelReason);

    /**
     * 用户签到
     *
     * @param reservationId 预约ID
     * @return 结果
     */
    public int checkinReservation(Long reservationId);

    /**
     * 用户签退
     *
     * @param reservationId 预约ID
     * @return 结果
     */
    public int checkoutReservation(Long reservationId);

    /**
     * 批量删除座位预约记录
     *
     * @param reservationIds 需要删除的预约ID
     * @return 结果
     */
    public int deleteReservationByIds(Long[] reservationIds);

    /**
     * 删除座位预约记录信息
     *
     * @param reservationId 预约ID
     * @return 结果
     */
    public int deleteReservationById(Long reservationId);

    /**
     * 检查座位是否可预约
     *
     * @param seatId 座位ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return true可预约，false不可预约
     */
    public boolean checkSeatAvailable(Long seatId, Date startTime, Date endTime);

    /**
     * 创建预约
     *
     * @param userId 用户ID
     * @param seatId 座位ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 预约记录
     */
    public Reservation createReservation(Long userId, Long seatId, Date startTime, Date endTime);

    /**
     * 验证预约规则
     *
     * @param userId 用户ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 验证通过返回null，验证失败返回错误信息
     */
    public String validateReservationRules(Long userId, Date startTime, Date endTime);

    /**
     * 更新过期预约状态
     */
    public void updateExpiredReservations();
}
