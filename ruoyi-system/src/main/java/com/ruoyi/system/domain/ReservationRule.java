package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 预约规则表 sr_reservation_rule
 *
 * @author ruoyi
 */
public class ReservationRule extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 规则ID */
    private Long ruleId;

    /** 规则名称 */
    private String ruleName;

    /** 规则类型（1预约时长 2预约次数 3取消规则 4迟到惩罚） */
    private String ruleType;

    /** 最大预约天数 */
    private Integer maxDays;

    /** 最大预约小时数 */
    private Integer maxHours;

    /** 每日最大预约次数 */
    private Integer maxDailyCount;

    /** 取消截止时间（分钟） */
    private Integer cancelDeadline;

    /** 迟到扣分 */
    private Integer latePenalty;

    /** 缺席扣分 */
    private Integer absencePenalty;

    /** 状态（0正常 1停用） */
    private String status;

    public void setRuleId(Long ruleId)
    {
        this.ruleId = ruleId;
    }

    public Long getRuleId()
    {
        return ruleId;
    }

    public void setRuleName(String ruleName)
    {
        this.ruleName = ruleName;
    }

    public String getRuleName()
    {
        return ruleName;
    }

    public void setRuleType(String ruleType)
    {
        this.ruleType = ruleType;
    }

    public String getRuleType()
    {
        return ruleType;
    }

    public void setMaxDays(Integer maxDays)
    {
        this.maxDays = maxDays;
    }

    public Integer getMaxDays()
    {
        return maxDays;
    }

    public void setMaxHours(Integer maxHours)
    {
        this.maxHours = maxHours;
    }

    public Integer getMaxHours()
    {
        return maxHours;
    }

    public void setMaxDailyCount(Integer maxDailyCount)
    {
        this.maxDailyCount = maxDailyCount;
    }

    public Integer getMaxDailyCount()
    {
        return maxDailyCount;
    }

    public void setCancelDeadline(Integer cancelDeadline)
    {
        this.cancelDeadline = cancelDeadline;
    }

    public Integer getCancelDeadline()
    {
        return cancelDeadline;
    }

    public void setLatePenalty(Integer latePenalty)
    {
        this.latePenalty = latePenalty;
    }

    public Integer getLatePenalty()
    {
        return latePenalty;
    }

    public void setAbsencePenalty(Integer absencePenalty)
    {
        this.absencePenalty = absencePenalty;
    }

    public Integer getAbsencePenalty()
    {
        return absencePenalty;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ruleId", getRuleId())
            .append("ruleName", getRuleName())
            .append("ruleType", getRuleType())
            .append("maxDays", getMaxDays())
            .append("maxHours", getMaxHours())
            .append("maxDailyCount", getMaxDailyCount())
            .append("cancelDeadline", getCancelDeadline())
            .append("latePenalty", getLatePenalty())
            .append("absencePenalty", getAbsencePenalty())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
