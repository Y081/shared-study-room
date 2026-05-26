package com.ruoyi.system.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.system.domain.StudyCheckin;
import com.ruoyi.system.domain.UserPoints;
import com.ruoyi.system.mapper.StudyCheckinMapper;
import com.ruoyi.system.service.IStudyCheckinService;
import com.ruoyi.system.service.IUserPointsService;

/**
 * 学习打卡Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class StudyCheckinServiceImpl implements IStudyCheckinService
{
    @Autowired
    private StudyCheckinMapper checkinMapper;

    @Autowired
    private IUserPointsService userPointsService;

    /**
     * 查询学习打卡
     *
     * @param checkinId 打卡ID
     * @return 学习打卡
     */
    @Override
    public StudyCheckin selectCheckinById(Long checkinId)
    {
        return checkinMapper.selectCheckinById(checkinId);
    }

    /**
     * 查询学习打卡列表
     *
     * @param checkin 学习打卡
     * @return 学习打卡
     */
    @Override
    public List<StudyCheckin> selectCheckinList(StudyCheckin checkin)
    {
        return checkinMapper.selectCheckinList(checkin);
    }

    /**
     * 查询用户打卡列表
     *
     * @param userId 用户ID
     * @return 打卡集合
     */
    @Override
    public List<StudyCheckin> selectCheckinsByUserId(Long userId)
    {
        return checkinMapper.selectCheckinsByUserId(userId);
    }

    /**
     * 查询打卡排行榜
     *
     * @param limit 数量限制
     * @return 打卡列表
     */
    @Override
    public List<StudyCheckin> selectCheckinRanking(int limit)
    {
        return checkinMapper.selectCheckinRanking(limit);
    }

    /**
     * 新增学习打卡
     *
     * @param checkin 学习打卡
     * @return 结果
     */
    @Override
    public int insertCheckin(StudyCheckin checkin)
    {
        return checkinMapper.insertCheckin(checkin);
    }

    /**
     * 用户今日打卡
     *
     * @param userId 用户ID
     * @param studyContent 学习内容
     * @param studyDuration 学习时长
     * @return 打卡记录
     */
    @Override
    @Transactional
    public StudyCheckin todayCheckin(Long userId, String studyContent, Integer studyDuration)
    {
        String userName = SecurityUtils.getUsername();
        Date checkinDate = new Date();

        // 查询连续打卡天数
        int continuousDays = checkinMapper.selectContinuousDays(userId);

        // 计算积分奖励
        int pointsReward = 10; // 基础积分
        if (continuousDays >= 30)
        {
            pointsReward = 50;
        }
        else if (continuousDays >= 7)
        {
            pointsReward = 20;
        }
        else if (continuousDays >= 3)
        {
            pointsReward = 15;
        }

        // 创建打卡记录
        StudyCheckin checkin = new StudyCheckin();
        checkin.setUserId(userId);
        checkin.setUserName(userName);
        checkin.setCheckinDate(checkinDate);
        checkin.setCheckinTime(checkinDate);
        checkin.setStudyContent(studyContent);
        checkin.setStudyDuration(studyDuration);
        checkin.setMoodStatus("1"); // 默认开心
        checkin.setPointsReward(pointsReward);
        checkin.setContinuousDays(continuousDays + 1);

        insertCheckin(checkin);

        // 更新用户积分
        updateUserPoints(userId, pointsReward, continuousDays + 1);

        return checkin;
    }

    /**
     * 修改学习打卡
     *
     * @param checkin 学习打卡
     * @return 结果
     */
    @Override
    public int updateCheckin(StudyCheckin checkin)
    {
        return checkinMapper.updateCheckin(checkin);
    }

    /**
     * 删除学习打卡对象
     *
     * @param ids 需要删除的打卡ID
     * @return 结果
     */
    @Override
    public int deleteCheckinByIds(String ids)
    {
        return checkinMapper.deleteCheckinByIds(Convert.toLongArray(ids));
    }

    /**
     * 删除学习打卡对象（数组参数）
     *
     * @param checkinIds 需要删除的打卡ID数组
     * @return 结果
     */
    @Override
    public int deleteCheckinByIds(Long[] checkinIds)
    {
        return checkinMapper.deleteCheckinByIds(checkinIds);
    }

    /**
     * 删除学习打卡信息
     *
     * @param checkinId 打卡ID
     * @return 结果
     */
    @Override
    public int deleteCheckinById(Long checkinId)
    {
        return checkinMapper.deleteCheckinById(checkinId);
    }

    /**
     * 检查今日是否已打卡
     *
     * @param userId 用户ID
     * @return true已打卡，false未打卡
     */
    @Override
    public boolean hasTodayCheckin(Long userId)
    {
        StudyCheckin checkin = checkinMapper.selectTodayCheckin(userId, new Date());
        return checkin != null;
    }

    /**
     * 获取用户连续打卡天数
     *
     * @param userId 用户ID
     * @return 连续天数
     */
    @Override
    public int getContinuousDays(Long userId)
    {
        try {
            return checkinMapper.selectContinuousDays(userId);
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 获取用户累计打卡天数
     *
     * @param userId 用户ID
     * @return 累计天数
     */
    @Override
    public int getTotalCheckinDays(Long userId)
    {
        try {
            return checkinMapper.selectTotalCheckinDays(userId);
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 更新用户积分
     *
     * @param userId 用户ID
     * @param pointsReward 奖励积分
     * @param continuousDays 连续打卡天数
     */
    private void updateUserPoints(Long userId, int pointsReward, int continuousDays)
    {
        try {
            // 查询用户积分记录
            UserPoints userPoints = userPointsService.selectUserPointsByUserId(userId);

            if (userPoints == null) {
                // 如果不存在，创建新记录
                userPoints = new UserPoints();
                userPoints.setUserId(userId);
                userPoints.setTotalPoints(pointsReward);
                userPoints.setAvailablePoints(pointsReward);
                userPoints.setFrozenPoints(0);
                userPoints.setUserLevel(1);
                userPoints.setCheckinDays(1);
                userPoints.setContinuousDays(continuousDays);
                userPoints.setReservationCount(0);
                userPointsService.insertUserPoints(userPoints);
            } else {
                // 如果存在，更新记录
                userPoints.setTotalPoints(userPoints.getTotalPoints() + pointsReward);
                userPoints.setAvailablePoints(userPoints.getAvailablePoints() + pointsReward);
                userPoints.setCheckinDays(userPoints.getCheckinDays() + 1);
                userPoints.setContinuousDays(continuousDays);

                // 根据积分更新用户等级
                int totalPoints = userPoints.getTotalPoints();
                if (totalPoints >= 1000) {
                    userPoints.setUserLevel(5); // VIP5
                } else if (totalPoints >= 500) {
                    userPoints.setUserLevel(4); // VIP4
                } else if (totalPoints >= 200) {
                    userPoints.setUserLevel(3); // VIP3
                } else if (totalPoints >= 100) {
                    userPoints.setUserLevel(2); // VIP2
                } else {
                    userPoints.setUserLevel(1); // VIP1
                }

                userPointsService.updateUserPoints(userPoints);
            }

            System.out.println("========== 更新用户积分 ==========");
            System.out.println("用户ID: " + userId);
            System.out.println("奖励积分: " + pointsReward);
            System.out.println("连续天数: " + continuousDays);
            System.out.println("总积分: " + userPoints.getTotalPoints());
            System.out.println("用户等级: " + userPoints.getUserLevel());
            System.out.println("=================================");
        } catch (Exception e) {
            System.err.println("更新用户积分失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
