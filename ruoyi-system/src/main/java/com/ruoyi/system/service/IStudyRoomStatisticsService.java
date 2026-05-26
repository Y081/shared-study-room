package com.ruoyi.system.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.domain.StatisticsDTO;

/**
 * 学习室统计Service接口
 *
 * @author ruoyi
 */
public interface IStudyRoomStatisticsService
{
    /**
     * 获取统计数据概览
     *
     * @return 统计数据
     */
    public StatisticsDTO getStatisticsOverview();

    /**
     * 按日期统计预约数量
     *
     * @param days 天数
     * @return 统计列表
     */
    public List<Map<String, Object>> getReservationByDate(Integer days);

    /**
     * 按日期统计打卡数量
     *
     * @param days 天数
     * @return 统计列表
     */
    public List<Map<String, Object>> getCheckinByDate(Integer days);

    /**
     * 统计各学习室预约数量
     *
     * @return 统计列表
     */
    public List<Map<String, Object>> getReservationByRoom();

    /**
     * 统计各时段预约分布
     *
     * @return 统计列表
     */
    public List<Map<String, Object>> getReservationByTime();

    /**
     * 统计学习打卡排行榜
     *
     * @param limit 数量限制
     * @return 排行榜
     */
    public List<Map<String, Object>> getCheckinRanking(Integer limit);

    /**
     * 统计用户积分排行
     *
     * @param limit 数量限制
     * @return 排行榜
     */
    public List<Map<String, Object>> getPointsRanking(Integer limit);

    /**
     * 获取学习室使用率统计
     *
     * @return 使用率列表
     */
    public List<Map<String, Object>> getRoomUsageRate();
}
