package com.ruoyi.system.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.system.domain.UserPoints;

/**
 * 用户积分Mapper接口
 *
 * @author ruoyi
 */
public interface UserPointsMapper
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
     * 增加积分
     *
     * @param userId 用户ID
     * @param points 积分数量
     * @return 结果
     */
    public int addPoints(@Param("userId") Long userId, @Param("points") Integer points);

    /**
     * 扣除积分
     *
     * @param userId 用户ID
     * @param points 积分数量
     * @return 结果
     */
    public int deductPoints(@Param("userId") Long userId, @Param("points") Integer points);

    /**
     * 冻结积分
     *
     * @param userId 用户ID
     * @param points 积分数量
     * @return 结果
     */
    public int freezePoints(@Param("userId") Long userId, @Param("points") Integer points);

    /**
     * 解冻积分
     *
     * @param userId 用户ID
     * @param points 积分数量
     * @return 结果
     */
    public int unfreezePoints(@Param("userId") Long userId, @Param("points") Integer points);

    /**
     * 删除用户积分
     *
     * @param pointsId 用户积分ID
     * @return 结果
     */
    public int deleteUserPointsById(Long pointsId);

    /**
     * 批量删除用户积分
     *
     * @param pointsIds 需要删除的用户积分ID
     * @return 结果
     */
    public int deleteUserPointsByIds(Long[] pointsIds);
}
