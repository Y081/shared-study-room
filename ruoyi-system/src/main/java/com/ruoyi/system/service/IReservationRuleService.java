package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.ReservationRule;

/**
 * 预约规则Service接口
 *
 * @author ruoyi
 */
public interface IReservationRuleService
{
    /**
     * 查询预约规则
     *
     * @param ruleId 预约规则ID
     * @return 预约规则
     */
    public ReservationRule selectReservationRuleById(Long ruleId);

    /**
     * 查询预约规则列表
     *
     * @param reservationRule 预约规则
     * @return 预约规则集合
     */
    public List<ReservationRule> selectReservationRuleList(ReservationRule reservationRule);

    /**
     * 查询当前有效的预约规则
     *
     * @param ruleType 规则类型
     * @return 预约规则
     */
    public ReservationRule selectCurrentRule(String ruleType);

    /**
     * 新增预约规则
     *
     * @param reservationRule 预约规则
     * @return 结果
     */
    public int insertReservationRule(ReservationRule reservationRule);

    /**
     * 修改预约规则
     *
     * @param reservationRule 预约规则
     * @return 结果
     */
    public int updateReservationRule(ReservationRule reservationRule);

    /**
     * 批量删除预约规则
     *
     * @param ruleIds 需要删除的预约规则ID
     * @return 结果
     */
    public int deleteReservationRuleByIds(Long[] ruleIds);

    /**
     * 删除预约规则信息
     *
     * @param ruleId 预约规则ID
     * @return 结果
     */
    public int deleteReservationRuleById(Long ruleId);
}
