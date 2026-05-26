package com.ruoyi.system.mapper;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;

/**
 * 学习室统计Mapper接口
 *
 * @author ruoyi
 */
public interface StudyRoomStatisticsMapper
{
    /**
     * 获取今日预约数
     *
     * @return 预约数量
     */
    public Integer selectTodayReservations();

    /**
     * 获取今日打卡数
     *
     * @return 打卡数量
     */
    public Integer selectTodayCheckins();

    /**
     * 获取当前在座人数
     *
     * @return 在座人数
     */
    public Integer selectCurrentUsers();

    /**
     * 获取总用户数
     *
     * @return 用户总数
     */
    public Integer selectTotalUsers();

    /**
     * 获取本周预约数
     *
     * @return 预约数量
     */
    public Integer selectWeekReservations();

    /**
     * 获取本月预约数
     *
     * @return 预约数量
     */
    public Integer selectMonthReservations();

    /**
     * 获取活跃用户数（近7天有打卡或预约的用户）
     *
     * @return 活跃用户数
     */
    public Integer selectActiveUsers();

    /**
     * 按日期统计预约数量（最近30天）
     *
     * @param days 天数
     * @return 统计列表
     */
    public List<Map<String, Object>> selectReservationByDate(@Param("days") Integer days);

    /**
     * 按日期统计打卡数量（最近30天）
     *
     * @param days 天数
     * @return 统计列表
     */
    public List<Map<String, Object>> selectCheckinByDate(@Param("days") Integer days);

    /**
     * 统计各学习室预约数量
     *
     * @return 统计列表
     */
    public List<Map<String, Object>> selectReservationByRoom();

    /**
     * 统计各时段预约分布
     *
     * @return 统计列表
     */
    public List<Map<String, Object>> selectReservationByTime();

    /**
     * 统计学习打卡排行榜
     *
     * @param limit 数量限制
     * @return 排行榜
     */
    public List<Map<String, Object>> selectCheckinRanking(@Param("limit") Integer limit);

    /**
     * 统计用户积分排行
     *
     * @param limit 数量限制
     * @return 排行榜
     */
    public List<Map<String, Object>> selectPointsRanking(@Param("limit") Integer limit);

    /**
     * 获取学习室使用率统计
     *
     * @return 使用率列表
     */
    public List<Map<String, Object>> selectRoomUsageRate();
}
