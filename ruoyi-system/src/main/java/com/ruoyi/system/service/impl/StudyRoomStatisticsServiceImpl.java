package com.ruoyi.system.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.domain.StatisticsDTO;
import com.ruoyi.system.mapper.StudyRoomStatisticsMapper;
import com.ruoyi.system.service.IStudyRoomStatisticsService;

/**
 * 学习室统计Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class StudyRoomStatisticsServiceImpl implements IStudyRoomStatisticsService
{
    @Autowired
    private StudyRoomStatisticsMapper statisticsMapper;

    /**
     * 获取统计数据概览
     *
     * @return 统计数据
     */
    @Override
    public StatisticsDTO getStatisticsOverview()
    {
        StatisticsDTO dto = new StatisticsDTO();
        dto.setTodayReservations(statisticsMapper.selectTodayReservations());
        dto.setTodayCheckins(statisticsMapper.selectTodayCheckins());
        dto.setCurrentUsers(statisticsMapper.selectCurrentUsers());
        dto.setTotalUsers(statisticsMapper.selectTotalUsers());
        dto.setWeekReservations(statisticsMapper.selectWeekReservations());
        dto.setMonthReservations(statisticsMapper.selectMonthReservations());
        dto.setActiveUsers(statisticsMapper.selectActiveUsers());

        // 计算学习室使用率
        List<Map<String, Object>> roomUsage = statisticsMapper.selectRoomUsageRate();
        if (roomUsage != null && !roomUsage.isEmpty())
        {
            double totalUsage = 0;
            int count = 0;
            for (Map<String, Object> room : roomUsage)
            {
                Object rate = room.get("usageRate");
                if (rate != null)
                {
                    totalUsage += ((Number) rate).doubleValue();
                    count++;
                }
            }
            if (count > 0)
            {
                dto.setRoomUsageRate(BigDecimal.valueOf(totalUsage / count).setScale(2, RoundingMode.HALF_UP));
            }
        }

        return dto;
    }

    /**
     * 按日期统计预约数量
     *
     * @param days 天数
     * @return 统计列表
     */
    @Override
    public List<Map<String, Object>> getReservationByDate(Integer days)
    {
        return statisticsMapper.selectReservationByDate(days);
    }

    /**
     * 按日期统计打卡数量
     *
     * @param days 天数
     * @return 统计列表
     */
    @Override
    public List<Map<String, Object>> getCheckinByDate(Integer days)
    {
        return statisticsMapper.selectCheckinByDate(days);
    }

    /**
     * 统计各学习室预约数量
     *
     * @return 统计列表
     */
    @Override
    public List<Map<String, Object>> getReservationByRoom()
    {
        return statisticsMapper.selectReservationByRoom();
    }

    /**
     * 统计各时段预约分布
     *
     * @return 统计列表
     */
    @Override
    public List<Map<String, Object>> getReservationByTime()
    {
        return statisticsMapper.selectReservationByTime();
    }

    /**
     * 统计学习打卡排行榜
     *
     * @param limit 数量限制
     * @return 排行榜
     */
    @Override
    public List<Map<String, Object>> getCheckinRanking(Integer limit)
    {
        return statisticsMapper.selectCheckinRanking(limit);
    }

    /**
     * 统计用户积分排行
     *
     * @param limit 数量限制
     * @return 排行榜
     */
    @Override
    public List<Map<String, Object>> getPointsRanking(Integer limit)
    {
        return statisticsMapper.selectPointsRanking(limit);
    }

    /**
     * 获取学习室使用率统计
     *
     * @return 使用率列表
     */
    @Override
    public List<Map<String, Object>> getRoomUsageRate()
    {
        return statisticsMapper.selectRoomUsageRate();
    }
}
