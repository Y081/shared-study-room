package com.ruoyi.web.controller.studyroom;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.domain.StatisticsDTO;
import com.ruoyi.system.service.IStudyRoomStatisticsService;

/**
 * 学习室统计Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/studyroom/statistics")
public class StudyRoomStatisticsController
{
    @Autowired
    private IStudyRoomStatisticsService statisticsService;

    /**
     * 获取统计数据概览
     */
    @GetMapping("/overview")
    public AjaxResult getOverview()
    {
        StatisticsDTO dto = statisticsService.getStatisticsOverview();
        return AjaxResult.success(dto);
    }

    /**
     * 获取预约趋势数据
     */
    @GetMapping("/reservation/trend")
    public AjaxResult getReservationTrend(@RequestParam(defaultValue = "30") Integer days)
    {
        List<Map<String, Object>> data = statisticsService.getReservationByDate(days);
        return AjaxResult.success(data);
    }

    /**
     * 获取打卡趋势数据
     */
    @GetMapping("/checkin/trend")
    public AjaxResult getCheckinTrend(@RequestParam(defaultValue = "30") Integer days)
    {
        List<Map<String, Object>> data = statisticsService.getCheckinByDate(days);
        return AjaxResult.success(data);
    }

    /**
     * 获取学习室预约统计
     */
    @GetMapping("/reservation/byroom")
    public AjaxResult getReservationByRoom()
    {
        List<Map<String, Object>> data = statisticsService.getReservationByRoom();
        System.out.println("========== 学习室预约统计调试 ==========");
        System.out.println("查询结果数量: " + (data != null ? data.size() : 0));
        if (data != null && !data.isEmpty()) {
            for (int i = 0; i < data.size(); i++) {
                Map<String, Object> room = data.get(i);
                System.out.println("记录" + (i + 1) + ": " + room);
                System.out.println("  - room_id: " + room.get("room_id"));
                System.out.println("  - room_name: " + room.get("room_name"));
                System.out.println("  - reservationCount: " + room.get("reservationCount"));
            }
        } else {
            System.out.println("查询结果为空！");
        }
        System.out.println("=======================================");
        return AjaxResult.success(data);
    }

    /**
     * 获取时段预约分布
     */
    @GetMapping("/reservation/bytime")
    public AjaxResult getReservationByTime()
    {
        List<Map<String, Object>> data = statisticsService.getReservationByTime();
        return AjaxResult.success(data);
    }

    /**
     * 获取打卡排行榜
     */
    @GetMapping("/checkin/ranking")
    public AjaxResult getCheckinRanking(@RequestParam(defaultValue = "10") Integer limit)
    {
        List<Map<String, Object>> data = statisticsService.getCheckinRanking(limit);
        return AjaxResult.success(data);
    }

    /**
     * 获取积分排行榜
     */
    @GetMapping("/points/ranking")
    public AjaxResult getPointsRanking(@RequestParam(defaultValue = "10") Integer limit)
    {
        List<Map<String, Object>> data = statisticsService.getPointsRanking(limit);
        return AjaxResult.success(data);
    }

    /**
     * 获取学习室使用率
     */
    @GetMapping("/room/usage")
    public AjaxResult getRoomUsage()
    {
        List<Map<String, Object>> data = statisticsService.getRoomUsageRate();
        return AjaxResult.success(data);
    }
}
