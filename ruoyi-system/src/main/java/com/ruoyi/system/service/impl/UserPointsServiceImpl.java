package com.ruoyi.system.service.impl;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.system.domain.PointsRecord;
import com.ruoyi.system.domain.UserPoints;
import com.ruoyi.system.mapper.PointsRecordMapper;
import com.ruoyi.system.mapper.ReservationMapper;
import com.ruoyi.system.mapper.StudyCheckinMapper;
import com.ruoyi.system.mapper.UserPointsMapper;
import com.ruoyi.system.service.IUserPointsService;

/**
 * 用户积分Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class UserPointsServiceImpl implements IUserPointsService
{
    @Autowired
    private UserPointsMapper userPointsMapper;

    @Autowired
    private StudyCheckinMapper checkinMapper;

    @Autowired
    private PointsRecordMapper pointsRecordMapper;

    @Autowired
    private ReservationMapper reservationMapper;

    /**
     * 查询用户积分
     *
     * @param pointsId 用户积分ID
     * @return 用户积分
     */
    @Override
    public UserPoints selectUserPointsById(Long pointsId)
    {
        return userPointsMapper.selectUserPointsById(pointsId);
    }

    /**
     * 查询用户积分
     *
     * @param userId 用户ID
     * @return 用户积分
     */
    @Override
    public UserPoints selectUserPointsByUserId(Long userId)
    {
        return userPointsMapper.selectUserPointsByUserId(userId);
    }

    /**
     * 查询用户积分列表
     *
     * @param userPoints 用户积分
     * @return 用户积分
     */
    @Override
    public List<UserPoints> selectUserPointsList(UserPoints userPoints)
    {
        return userPointsMapper.selectUserPointsList(userPoints);
    }

    /**
     * 查询积分排行榜
     *
     * @return 用户积分集合
     */
    @Override
    public List<UserPoints> selectPointsRanking()
    {
        return userPointsMapper.selectPointsRanking();
    }

    /**
     * 新增用户积分
     *
     * @param userPoints 用户积分
     * @return 结果
     */
    @Override
    public int insertUserPoints(UserPoints userPoints)
    {
        return userPointsMapper.insertUserPoints(userPoints);
    }

    /**
     * 修改用户积分
     *
     * @param userPoints 用户积分
     * @return 结果
     */
    @Override
    public int updateUserPoints(UserPoints userPoints)
    {
        return userPointsMapper.updateUserPoints(userPoints);
    }

    /**
     * 批量删除用户积分
     *
     * @param pointsIds 需要删除的用户积分ID
     * @return 结果
     */
    @Override
    public int deleteUserPointsByIds(Long[] pointsIds)
    {
        return userPointsMapper.deleteUserPointsByIds(pointsIds);
    }

    /**
     * 删除用户积分信息
     *
     * @param pointsId 用户积分ID
     * @return 结果
     */
    @Override
    public int deleteUserPointsById(Long pointsId)
    {
        return userPointsMapper.deleteUserPointsById(pointsId);
    }

    /**
     * 增加积分
     *
     * @param userId 用户ID
     * @param points 积分数量
     * @param reason 调整原因
     * @return 结果
     */
    @Override
    @Transactional
    public int addPoints(Long userId, Integer points, String reason)
    {
        // 获取当前用户积分
        UserPoints userPoints = userPointsMapper.selectUserPointsByUserId(userId);
        if (userPoints == null) {
            throw new RuntimeException("用户积分记录不存在");
        }

        int beforePoints = userPoints.getTotalPoints();
        int result = userPointsMapper.addPoints(userId, points);

        // 创建积分记录
        createPointsRecord(userId, "1", points, beforePoints, beforePoints + points, "6", reason);

        return result;
    }

    /**
     * 扣除积分
     *
     * @param userId 用户ID
     * @param points 积分数量
     * @param reason 调整原因
     * @return 结果
     */
    @Override
    @Transactional
    public int deductPoints(Long userId, Integer points, String reason)
    {
        // 获取当前用户积分
        UserPoints userPoints = userPointsMapper.selectUserPointsByUserId(userId);
        if (userPoints == null) {
            throw new RuntimeException("用户积分记录不存在");
        }

        int beforePoints = userPoints.getTotalPoints();
        int result = userPointsMapper.deductPoints(userId, points);

        // 创建积分记录
        createPointsRecord(userId, "2", points, beforePoints, beforePoints - points, "6", reason);

        return result;
    }

    /**
     * 初始化用户积分
     *
     * @param userId 用户ID
     * @return 结果
     */
    @Override
    @Transactional
    public int initUserPoints(Long userId)
    {
        UserPoints userPoints = new UserPoints();
        userPoints.setUserId(userId);
        userPoints.setTotalPoints(0);
        userPoints.setAvailablePoints(0);
        userPoints.setFrozenPoints(0);
        userPoints.setUserLevel(1);
        userPoints.setCheckinDays(0);
        userPoints.setContinuousDays(0);
        userPoints.setReservationCount(0);
        return userPointsMapper.insertUserPoints(userPoints);
    }

    /**
     * 同步打卡记录到积分表
     * 为所有有打卡记录但没有积分记录的用户创建积分记录
     *
     * @return 同步的用户数量
     */
    @Override
    @Transactional
    public int syncCheckinToPoints()
    {
        // 查询有打卡记录的用户及其统计数据
        List<Map<String, Object>> checkinStats = checkinMapper.selectCheckinStatsForSync();

        int count = 0;
        for (Map<String, Object> stat : checkinStats)
        {
            Long userId = ((Number) stat.get("user_id")).longValue();

            // 检查是否已有积分记录
            UserPoints existingPoints = userPointsMapper.selectUserPointsByUserId(userId);
            if (existingPoints == null)
            {
                // 创建积分记录
                UserPoints userPoints = new UserPoints();
                userPoints.setUserId(userId);
                userPoints.setTotalPoints(0);
                userPoints.setAvailablePoints(0);
                userPoints.setFrozenPoints(0);
                userPoints.setUserLevel(1);
                userPoints.setCheckinDays(((Number) stat.get("checkin_days")).intValue());
                userPoints.setContinuousDays(((Number) stat.get("continuous_days")).intValue());
                userPoints.setReservationCount(0);
                userPointsMapper.insertUserPoints(userPoints);
                count++;
            }
        }

        System.out.println("========== 同步打卡记录到积分表 ==========");
        System.out.println("同步用户数量: " + count);
        System.out.println("========================================");

        return count;
    }

    /**
     * 创建积分记录
     *
     * @param userId 用户ID
     * @param changeType 变更类型（1增加 2减少）
     * @param changePoints 变更积分
     * @param beforePoints 变更前积分
     * @param afterPoints 变更后积分
     * @param pointsSource 积分来源
     * @param sourceDesc 来源描述
     */
    private void createPointsRecord(Long userId, String changeType, int changePoints,
                                    int beforePoints, int afterPoints, String pointsSource, String sourceDesc)
    {
        try {
            PointsRecord record = new PointsRecord();
            record.setUserId(userId);
            record.setUserName(SecurityUtils.getUsername());
            record.setChangeType(changeType);
            record.setChangePoints(changePoints);
            record.setBeforePoints(beforePoints);
            record.setAfterPoints(afterPoints);
            record.setPointsSource(pointsSource);
            record.setSourceDesc(sourceDesc);
            pointsRecordMapper.insertPointsRecord(record);
        } catch (Exception e) {
            System.err.println("创建积分记录失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 同步预约记录到积分表
     * 为所有有预约记录的用户更新预约次数
     *
     * @return 同步的用户数量
     */
    @Override
    @Transactional
    public int syncReservationToPoints()
    {
        // 查询有预约记录的用户及其预约次数
        List<Map<String, Object>> reservationStats = reservationMapper.selectReservationStatsForSync();

        int count = 0;
        for (Map<String, Object> stat : reservationStats)
        {
            Long userId = ((Number) stat.get("user_id")).longValue();
            Integer reservationCount = ((Number) stat.get("reservation_count")).intValue();

            // 检查是否已有积分记录
            UserPoints userPoints = userPointsMapper.selectUserPointsByUserId(userId);
            if (userPoints != null)
            {
                // 更新预约次数
                userPoints.setReservationCount(reservationCount);
                userPointsMapper.updateUserPoints(userPoints);
                count++;
            }
        }

        System.out.println("========== 同步预约记录到积分表 ==========");
        System.out.println("同步用户数量: " + count);
        System.out.println("=========================================");

        return count;
    }
}
