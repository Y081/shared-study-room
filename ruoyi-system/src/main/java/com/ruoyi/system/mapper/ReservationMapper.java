package com.ruoyi.system.mapper;

import java.util.List;
import java.util.Map;
import java.util.Date;
import com.ruoyi.system.domain.Reservation;
import org.apache.ibatis.annotations.Param;

/**
 * 座位预约记录Mapper接口
 *
 * @author ruoyi
 */
public interface ReservationMapper
{
    /**
     * 查询座位预约记录
     *
     * @param reservationId 预约ID
     * @return 座位预约记录
     */
    public Reservation selectReservationById(Long reservationId);

    /**
     * 根据预约编号查询
     *
     * @param reservationNo 预约编号
     * @return 座位预约记录
     */
    public Reservation selectReservationByNo(String reservationNo);

    /**
     * 查询座位预约记录列表
     *
     * @param reservation 座位预约记录
     * @return 座位预约记录集合
     */
    public List<Reservation> selectReservationList(Reservation reservation);

    /**
     * 查询用户的预约列表
     *
     * @param reservation 预约信息
     * @return 预约记录集合
     */
    public List<Reservation> selectUserReservations(Reservation reservation);

    /**
     * 查询座位的预约记录（按时间范围）
     *
     * @param seatId 座位ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 预约记录集合
     */
    public List<Reservation> selectSeatReservations(@Param("seatId") Long seatId, @Param("startTime") Date startTime, @Param("endTime") Date endTime);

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
     * 更新预约状态
     *
     * @param reservation 预约信息
     * @return 结果
     */
    public int updateReservationStatus(Reservation reservation);

    /**
     * 删除座位预约记录
     *
     * @param reservationId 预约ID
     * @return 结果
     */
    public int deleteReservationById(Long reservationId);

    /**
     * 批量删除座位预约记录
     *
     * @param reservationIds 需要删除的预约ID
     * @return 结果
     */
    public int deleteReservationByIds(Long[] reservationIds);

    /**
     * 检查座位是否可预约
     *
     * @param seatId 座位ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 预约数量
     */
    public int checkSeatAvailable(@Param("seatId") Long seatId, @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /**
     * 查询用户当日预约次数
     *
     * @param userId 用户ID
     * @param date 日期
     * @return 预约次数
     */
    public int countUserDailyReservations(@Param("userId") Long userId, @Param("date") Date date);

    /**
     * 更新过期的预约状态
     *
     * @return 结果
     */
    public int updateExpiredReservations();

    /**
     * 查询预约统计用于同步到积分表
     *
     * @return 预约统计列表
     */
    public List<Map<String, Object>> selectReservationStatsForSync();
}
