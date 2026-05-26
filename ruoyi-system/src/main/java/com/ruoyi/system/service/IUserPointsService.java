package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.UserPoints;

/**
 * 用户积分Service接口
 *
 * @author ruoyi
 */
public interface IUserPointsService
{
    /**
     * 查询用户积分
     *
     * @param pointsId 用户积分ID
     * @return 用户积分
     */
    public UserPoints selectUserPointsById(Long pointsId);

    /**
     * 查询用户积分
     *
     * @param userId 用户ID
     * @return 用户积分
     */
    public UserPoints selectUserPointsByUserId(Long userId);

    /**
     * 查询用户积分列表
     *
     * @param userPoints 用户积分
     * @return 用户积分集合
     */
    public List<UserPoints> selectUserPointsList(UserPoints userPoints);

    /**
     * 查询积分排行榜
     *
     * @return 用户积分集合
     */
    public List<UserPoints> selectPointsRanking();

    /**
     * 新增用户积分
     *
     * @param userPoints 用户积分
     * @return 结果
     */
    public int insertUserPoints(UserPoints userPoints);

    /**
     * 修改用户积分
     *
     * @param userPoints 用户积分
     * @return 结果
     */
    public int updateUserPoints(UserPoints userPoints);

    /**
     * 批量删除用户积分
     *
     * @param pointsIds 需要删除的用户积分ID
     * @return 结果
     */
    public int deleteUserPointsByIds(Long[] pointsIds);

    /**
     * 删除用户积分信息
     *
     * @param pointsId 用户积分ID
     * @return 结果
     */
    public int deleteUserPointsById(Long pointsId);

    /**
     * 增加积分
     *
     * @param userId 用户ID
     * @param points 积分数量
     * @param reason 调整原因
     * @return 结果
     */
    public int addPoints(Long userId, Integer points, String reason);

    /**
     * 扣除积分
     *
     * @param userId 用户ID
     * @param points 积分数量
     * @param reason 调整原因
     * @return 结果
     */
    public int deductPoints(Long userId, Integer points, String reason);

    /**
     * 初始化用户积分
     *
     * @param userId 用户ID
     * @return 结果
     */
    public int initUserPoints(Long userId);

    /**
     * 同步打卡记录到积分表（为所有有打卡记录但没有积分记录的用户创建积分记录）
     *
     * @return 同步的用户数量
     */
    public int syncCheckinToPoints();

    /**
     * 同步预约记录到积分表（为所有有预约记录的用户更新预约次数）
     *
     * @return 同步的用户数量
     */
    public int syncReservationToPoints();
}
