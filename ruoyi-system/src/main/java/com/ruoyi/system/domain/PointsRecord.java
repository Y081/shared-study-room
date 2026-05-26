package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 积分记录表 sr_points_record
 *
 * @author ruoyi
 */
public class PointsRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 记录ID */
    private Long recordId;

    /** 用户ID */
    private Long userId;

    /** 用户昵称 */
    private String userName;

    /** 变更类型（1增加 2减少 3冻结 4解冻） */
    private String changeType;

    /** 变更积分 */
    private Integer changePoints;

    /** 变更前积分 */
    private Integer beforePoints;

    /** 变更后积分 */
    private Integer afterPoints;

    /** 积分来源（1签到 2预约 3打卡 4兑换 5管理员调整） */
    private String pointsSource;

    /** 来源ID */
    private Long sourceId;

    /** 来源描述 */
    private String sourceDesc;

    public void setRecordId(Long recordId)
    {
        this.recordId = recordId;
    }

    public Long getRecordId()
    {
        return recordId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setUserName(String userName)
    {
        this.userName = userName;
    }

    public String getUserName()
    {
        return userName;
    }

    public void setChangeType(String changeType)
    {
        this.changeType = changeType;
    }

    public String getChangeType()
    {
        return changeType;
    }

    public void setChangePoints(Integer changePoints)
    {
        this.changePoints = changePoints;
    }

    public Integer getChangePoints()
    {
        return changePoints;
    }

    public void setBeforePoints(Integer beforePoints)
    {
        this.beforePoints = beforePoints;
    }

    public Integer getBeforePoints()
    {
        return beforePoints;
    }

    public void setAfterPoints(Integer afterPoints)
    {
        this.afterPoints = afterPoints;
    }

    public Integer getAfterPoints()
    {
        return afterPoints;
    }

    public void setPointsSource(String pointsSource)
    {
        this.pointsSource = pointsSource;
    }

    public String getPointsSource()
    {
        return pointsSource;
    }

    public void setSourceId(Long sourceId)
    {
        this.sourceId = sourceId;
    }

    public Long getSourceId()
    {
        return sourceId;
    }

    public void setSourceDesc(String sourceDesc)
    {
        this.sourceDesc = sourceDesc;
    }

    public String getSourceDesc()
    {
        return sourceDesc;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("recordId", getRecordId())
            .append("userId", getUserId())
            .append("userName", getUserName())
            .append("changeType", getChangeType())
            .append("changePoints", getChangePoints())
            .append("beforePoints", getBeforePoints())
            .append("afterPoints", getAfterPoints())
            .append("pointsSource", getPointsSource())
            .append("sourceId", getSourceId())
            .append("sourceDesc", getSourceDesc())
            .append("createTime", getCreateTime())
            .toString();
    }
}
