package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.StudyCheckin;

/**
 * 学习打卡Service接口
 *
 * @author ruoyi
 */
public interface IStudyCheckinService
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
    public List<StudyCheckin> selectCheckinsByUserId(Long userId);

    /**
     * 查询打卡排行榜
     *
     * @param limit 数量限制
     * @return 打卡列表
     */
    public List<StudyCheckin> selectCheckinRanking(int limit);

    /**
     * 新增学习打卡
     *
     * @param checkin 学习打卡
     * @return 结果
     */
    public int insertCheckin(StudyCheckin checkin);

    /**
     * 用户今日打卡
     *
     * @param userId 用户ID
     * @param studyContent 学习内容
     * @param studyDuration 学习时长
     * @return 打卡记录
     */
    public StudyCheckin todayCheckin(Long userId, String studyContent, Integer studyDuration);

    /**
     * 修改学习打卡
     *
     * @param checkin 学习打卡
     * @return 结果
     */
    public int updateCheckin(StudyCheckin checkin);

    /**
     * 批量删除学习打卡
     *
     * @param checkinIds 需要删除的打卡ID
     * @return 结果
     */
    public int deleteCheckinByIds(Long[] checkinIds);

    /**
     * 批量删除学习打卡（字符串参数）
     *
     * @param ids 需要删除的打卡ID字符串
     * @return 结果
     */
    public int deleteCheckinByIds(String ids);

    /**
     * 删除学习打卡信息
     *
     * @param checkinId 打卡ID
     * @return 结果
     */
    public int deleteCheckinById(Long checkinId);

    /**
     * 检查今日是否已打卡
     *
     * @param userId 用户ID
     * @return true已打卡，false未打卡
     */
    public boolean hasTodayCheckin(Long userId);

    /**
     * 获取用户连续打卡天数
     *
     * @param userId 用户ID
     * @return 连续天数
     */
    public int getContinuousDays(Long userId);

    /**
     * 获取用户累计打卡天数
     *
     * @param userId 用户ID
     * @return 累计天数
     */
    public int getTotalCheckinDays(Long userId);
}
