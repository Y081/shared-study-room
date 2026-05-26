package com.ruoyi.system.mapper;

import java.util.Date;
import java.util.List;
import java.util.Map;
import com.ruoyi.system.domain.StudyCheckin;
import org.apache.ibatis.annotations.Param;

/**
 * 学习打卡Mapper接口
 *
 * @author ruoyi
 */
public interface StudyCheckinMapper
{
    /**
     * 查询学习打卡
     *
     * @param checkinId 打卡ID
     * @return 学习打卡
     */
    public StudyCheckin selectCheckinById(Long checkinId);

    /**
     * 查询学习打卡列表
     *
     * @param checkin 学习打卡
     * @return 学习打卡集合
     */
    public List<StudyCheckin> selectCheckinList(StudyCheckin checkin);

    /**
     * 查询用户打卡列表
     *
     * @param userId 用户ID
     * @return 打卡集合
     */
    public List<StudyCheckin> selectCheckinsByUserId(@Param("userId") Long userId);

    /**
     * 查询今日打卡
     *
     * @param userId 用户ID
     * @param checkinDate 打卡日期
     * @return 学习打卡
     */
    public StudyCheckin selectTodayCheckin(@Param("userId") Long userId, @Param("checkinDate") Date checkinDate);

    /**
     * 查询用户连续打卡天数
     *
     * @param userId 用户ID
     * @return 连续天数
     */
    public int selectContinuousDays(@Param("userId") Long userId);

    /**
     * 查询用户累计打卡天数
     *
     * @param userId 用户ID
     * @return 累计天数
     */
    public int selectTotalCheckinDays(@Param("userId") Long userId);

    /**
     * 查询打卡排行榜
     *
     * @param limit 数量限制
     * @return 打卡列表
     */
    public List<StudyCheckin> selectCheckinRanking(@Param("limit") int limit);

    /**
     * 新增学习打卡
     *
     * @param checkin 学习打卡
     * @return 结果
     */
    public int insertCheckin(StudyCheckin checkin);

    /**
     * 修改学习打卡
     *
     * @param checkin 学习打卡
     * @return 结果
     */
    public int updateCheckin(StudyCheckin checkin);

    /**
     * 删除学习打卡
     *
     * @param checkinId 打卡ID
     * @return 结果
     */
    public int deleteCheckinById(Long checkinId);

    /**
     * 批量删除学习打卡
     *
     * @param checkinIds 需要删除的打卡ID
     * @return 结果
     */
    public int deleteCheckinByIds(Long[] checkinIds);

    /**
     * 查询打卡统计用于同步到积分表
     *
     * @return 打卡统计列表
     */
    public List<Map<String, Object>> selectCheckinStatsForSync();
}
