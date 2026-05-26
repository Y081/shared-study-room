package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.domain.ReservationRule;
import com.ruoyi.system.mapper.ReservationRuleMapper;
import com.ruoyi.system.service.IReservationRuleService;

/**
 * 预约规则Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class ReservationRuleServiceImpl implements IReservationRuleService
{
    @Autowired
    private ReservationRuleMapper reservationRuleMapper;

    /**
     * 查询预约规则
     *
     * @param ruleId 预约规则ID
     * @return 预约规则
     */
    @Override
    public ReservationRule selectReservationRuleById(Long ruleId)
    {
        return reservationRuleMapper.selectReservationRuleById(ruleId);
    }

    /**
     * 查询预约规则列表
     *
     * @param reservationRule 预约规则
     * @return 预约规则
     */
    @Override
    public List<ReservationRule> selectReservationRuleList(ReservationRule reservationRule)
    {
        return reservationRuleMapper.selectReservationRuleList(reservationRule);
    }

    /**
     * 查询当前有效的预约规则
     *
     * @param ruleType 规则类型
     * @return 预约规则
     */
    @Override
    public ReservationRule selectCurrentRule(String ruleType)
    {
        return reservationRuleMapper.selectCurrentRule(ruleType);
    }

    /**
     * 新增预约规则
     *
     * @param reservationRule 预约规则
     * @return 结果
     */
    @Override
    public int insertReservationRule(ReservationRule reservationRule)
    {
        return reservationRuleMapper.insertReservationRule(reservationRule);
    }

    /**
     * 修改预约规则
     *
     * @param reservationRule 预约规则
     * @return 结果
     */
    @Override
    public int updateReservationRule(ReservationRule reservationRule)
    {
        return reservationRuleMapper.updateReservationRule(reservationRule);
    }

    /**
     * 批量删除预约规则
     *
     * @param ruleIds 需要删除的预约规则ID
     * @return 结果
     */
    @Override
    public int deleteReservationRuleByIds(Long[] ruleIds)
    {
        return reservationRuleMapper.deleteReservationRuleByIds(ruleIds);
    }

    /**
     * 删除预约规则信息
     *
     * @param ruleId 预约规则ID
     * @return 结果
     */
    @Override
    public int deleteReservationRuleById(Long ruleId)
    {
        return reservationRuleMapper.deleteReservationRuleById(ruleId);
    }
}
